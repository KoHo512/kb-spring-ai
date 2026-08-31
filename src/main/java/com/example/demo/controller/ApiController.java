package com.example.demo.controller;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiController {

    @Autowired
    private ChatModel chatModel;

    @PostMapping("/chats")
    public String postChats(@RequestBody String message) {
        return chatModel.call(message);
    }
}