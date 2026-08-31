package com.example.demo.tool;

import com.example.demo.entity.ProductOrder;
import com.example.demo.repository.ProductOrderRepository;
import org.springframework.ai.chat.model.ToolContext;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProductOrderTool {

    @Autowired
    private ProductOrderRepository repository;

    @Tool(description = "상품 주문 목록 조회")
    // AI에게 개인정보 등 민감 정보 전달하지 않기 위해 ToolContext 사용
//    public String getProductOrders(@ToolParam(description = "회원이름") String memberName) {
    public String getProductOrders(ToolContext toolContext) {
        String memberName = (String) toolContext.getContext().get("username");
        var productOrders = repository.findByMemberName(memberName);

        if (productOrders.isEmpty()) return "주문 목록이 없습니다.";
        else {
            StringBuilder builder = new StringBuilder("주문 목록은 다음과 같습니다.\n");

            for (ProductOrder order : productOrders) {
                builder.append("주문번호: ").append(order.getOrderNumber());
                builder.append(", 상품이름: ").append(order.getProductName());
                builder.append(", 배송주소: ").append(order.getShippingAddress());
                builder.append(", 배송상태: ").append(order.getShippingStatus());
                builder.append("\n");
            }

            return builder.toString();
        }
    }

    @Tool(description = "상품 주문 취소")
    public String cancelProductOrder(@ToolParam(description = "주문번호") String orderNumber,
//                                     @ToolParam(description = "회원 이름") String memberName) {
                                     ToolContext toolContext) {
        String memberName = (String) toolContext.getContext().get("username");
        var productOrder = repository.findByOrderNumberAndMemberName(orderNumber, memberName);

        if (productOrder.isPresent()) {
            if ("배송중".equals(productOrder.get().getShippingStatus())) {
                return "배송중인 상품은 취소할 수 없습니다.";
            } else {
                repository.delete(productOrder.get());
                return "주문이 취소되었습니다.";
            }
        } else {
            return "존재하지 않는 주문입니다.";
        }
    }
}
