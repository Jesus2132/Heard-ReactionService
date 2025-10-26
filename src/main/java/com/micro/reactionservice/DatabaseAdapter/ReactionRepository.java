package com.micro.reactionservice.DatabaseAdapter;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import models.ReactionSchema;

@Repository
public interface ReactionRepository extends MongoRepository<ReactionSchema, String> {
    List<ReactionSchema> findByVoiceId(String voiceId);
    List<ReactionSchema> findByUserId(String userId);
    long countByVoiceIdAndType(String voiceId, models.ReactionSchema.Type type);
    boolean existsByUserIdAndVoiceIdAndType(String userId, String voiceId, models.ReactionSchema.Type type);
    void deleteByUserIdAndVoiceIdAndType(String userId, String voiceId, models.ReactionSchema.Type type);
}