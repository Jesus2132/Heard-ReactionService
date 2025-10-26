package com.micro.reactionservice.BuisnessLogic;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

import com.micro.reactionservice.DatabaseAdapter.ReactionRepository;

import models.ReactionSchema;

@Service
public class ReactionService {

    @Autowired
    private ReactionRepository repo;

    public ReactionSchema toggleReaction(String userId, String voiceId, models.ReactionSchema.Type type, String commentText) {
        boolean alreadyReacted = repo.existsByUserIdAndVoiceIdAndType(userId, voiceId, type);

        if (alreadyReacted) {
            repo.deleteByUserIdAndVoiceIdAndType(userId, voiceId, type);
            return null; // toggled off
        }

        ReactionSchema reaction = new ReactionSchema();
        reaction.setReactionId(UUID.randomUUID().toString());
        reaction.setUserId(userId);
        reaction.setVoiceId(voiceId);
        reaction.setType(type);
        reaction.setCommentText(commentText);
        reaction.setCreatedAt(new Date());

        return repo.save(reaction);
    }

    public Map<models.ReactionSchema.Type, Long> getReactionCounts(String voiceId) {
        Map<models.ReactionSchema.Type, Long> counts = new HashMap<>();
        for (models.ReactionSchema.Type type : models.ReactionSchema.Type.values()) {
            counts.put(type, repo.countByVoiceIdAndType(voiceId, type));
        }
        return counts;
    }

    public List<ReactionSchema> getReactionsForVoice(String voiceId) {
        return repo.findByVoiceId(voiceId);
    }
}
