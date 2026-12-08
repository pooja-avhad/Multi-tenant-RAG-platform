package com.loiane.spring_rag;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChatHistoryRepository
        extends JpaRepository<ChatHistory, Long> {

    // Get All Chat History of Authenticated User

    List<ChatHistory> findByOwnerIdOrderByCreatedAtDesc(
            Long ownerId
    );

    // Get Specific Conversation

    List<ChatHistory>
        findByOwnerIdAndConversationIdOrderByCreatedAtAscIdAsc(
            Long ownerId,
            String conversationId
    );

    // Check Conversation Ownership

    boolean existsByOwnerIdAndConversationId(
            Long ownerId,
            String conversationId
    );

    // Delete User's Specific Conversation

    long deleteByOwnerIdAndConversationId(
            Long ownerId,
            String conversationId
    );

    // Count User's Chat Records

    long countByOwnerId(Long ownerId);
}