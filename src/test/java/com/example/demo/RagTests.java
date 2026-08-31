package com.example.demo;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.ai.openai.OpenAiEmbeddingModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Slf4j
public class RagTests {

    @Autowired
    private OpenAiEmbeddingModel embeddingModel;

    @Test
    public void testEmbeddingSimple() {
        float[] embedding = embeddingModel.embed("""
              안녕하세요, 임베딩 테스트합니다.
              아무 문장이나 적어보라고 하십니다.
              """);

        log.info("벡터 좌표: {}", embedding);
    }
}
