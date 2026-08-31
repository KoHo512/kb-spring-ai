package com.example.demo.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiController {

//    @Autowired
//    private ChatModel chatModel;

    @Autowired
    private ChatClient chatClient;

    @Autowired
    private ChatMemory chatMemory;
    @Autowired
    private ChatModel chatModel;

    @PostMapping("/chats")
    public String postChats(@RequestParam("id") String id, @RequestBody String message) {
//        return chatModel.call(message);

        return chatClient.prompt()
//                .advisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .advisors(spec -> spec.param(ChatMemory.CONVERSATION_ID, id))
                .user(message)
                .call().content();
    }

//    // 대화에 id를 부여해서 관계형 DB에 대화 내용 저장
//    // ChatModel은 이런 식으로 문맥 관련 처리 작업 필요 => ChatClient는 필터(Advisor)가 처리해줌
//    @PostMapping("/api/v1/chats")
//    public String postChatModel(@RequestBody String message, @RequestParam("id") String id) {
//        chatMemory.add(id, UserMessage.builder().text(message).build());
//        var response = chatModel.call(Prompt.builder().messages(chatMemory.get(id)).build());
//        chatMemory.add(id, response.getResult().getOutput());
//        return response.getResult().getOutput().getText();
//    }
}
