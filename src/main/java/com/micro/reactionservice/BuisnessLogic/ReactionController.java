package com.micro.reactionservice.BuisnessLogic;

import models.ReactionSchema;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.micro.reactionservice.DatabaseAdapter.ReactionRepository;

import java.util.Date;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/reactions")
public class ReactionController {

    @Autowired
    private ReactionService service;
    @Autowired
    private ReactionRepository repository;

@PostMapping("/toggle")
public ReactionSchema toggleReaction(
        @RequestParam String voiceId,
        @RequestParam String userId,
        @RequestParam String type // <-- take as String first
) {
    ReactionSchema.Type reactionType = ReactionSchema.Type.valueOf(type.trim().toUpperCase());
    
    ReactionSchema reaction = new ReactionSchema();
    reaction.setVoiceId(voiceId);
    reaction.setUserId(userId);
    reaction.setType(reactionType);
    reaction.setCreatedAt(new Date());

    return repository.save(reaction);
}

    @GetMapping("/voice/{voiceId}/counts")
    public Map<models.ReactionSchema.Type, Long> getReactionCounts(@PathVariable String voiceId) {
        return service.getReactionCounts(voiceId);
    }

    @GetMapping("/voice/{voiceId}")
    public List<ReactionSchema> getReactionsForVoice(@PathVariable String voiceId) {
        return service.getReactionsForVoice(voiceId);
    }
}

