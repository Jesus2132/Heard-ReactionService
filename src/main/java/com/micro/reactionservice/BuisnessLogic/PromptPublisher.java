package com.micro.reactionservice.BuisnessLogic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;

import models.ReactionSchema;

@Service
public class PromptPublisher {

    @Autowired
    private StreamBridge streamBridge;

    public void publishPrompt(ReactionSchema prompt) {
        streamBridge.send("reationOUT", prompt);
        System.out.println("✅ Published reaction: " + prompt.getUserId());
    }
}
