package com.loiane.spring_rag;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class ChatHistoryService {

    private final ChatHistoryRepository chatHistoryRepository;

    public ChatHistoryService(
            ChatHistoryRepository chatHistoryRepository) {

        this.chatHistoryRepository = chatHistoryRepository;
    }

    // Validate Authenticated User

    private Long validateOwner(String ownerId) {

        if (ownerId == null ||
                !ownerId.matches("[1-9][0-9]*")) {

            throw new IllegalArgumentException(
                    "Invalid authenticated user."
            );
        }

        return Long.valueOf(ownerId);
    }

    // Validate Conversation ID

    private String validateConversation(String conversationId) {

        if (conversationId == null ||
                conversationId.length() != 36) {

            throw new IllegalArgumentException(
                    "Invalid conversation ID."
            );
        }

        return UUID.fromString(conversationId).toString();
    }

    // Create New Conversation ID

    public String createConversationId() {

        return UUID.randomUUID().toString();
    }

    // Save Question and AI Answer

    @Transactional
    public ChatHistory saveChat(
            String ownerId,
            String conversationId,
            String question,
            String answer) {

        Long userId = validateOwner(ownerId);

        String validConversationId =
                validateConversation(conversationId);

        if (question == null || question.isBlank() ||
                answer == null || answer.isBlank()) {

            throw new IllegalArgumentException(
                    "Question and answer are required."
            );
        }

        ChatHistory chatHistory = new ChatHistory();

        chatHistory.setOwnerId(userId);

        chatHistory.setConversationId(
                validConversationId
        );

        chatHistory.setQuestion(question);

        chatHistory.setAnswer(answer);

        return chatHistoryRepository.save(chatHistory);
    }

    // Get All Chat History of Current User

    @Transactional(readOnly = true)
    public List<ChatHistory> getAllHistory(
            String ownerId) {

        Long userId = validateOwner(ownerId);

        return chatHistoryRepository
                .findByOwnerIdOrderByCreatedAtDesc(userId);
    }

    // Get Specific Conversation

    @Transactional(readOnly = true)
    public List<ChatHistory> getConversation(
            String ownerId,
            String conversationId) {

        Long userId = validateOwner(ownerId);

        String validConversationId =
                validateConversation(conversationId);

        return chatHistoryRepository
                .findByOwnerIdAndConversationIdOrderByCreatedAtAscIdAsc(
                        userId,
                        validConversationId
                );
    }

    // Delete Specific Conversation

    @Transactional
    public boolean deleteConversation(
            String ownerId,
            String conversationId) {

        Long userId = validateOwner(ownerId);

        String validConversationId =
                validateConversation(conversationId);

        long deletedRecords = chatHistoryRepository
                .deleteByOwnerIdAndConversationId(
                        userId,
                        validConversationId
                );

        return deletedRecords > 0;
    }

    // Count User Chat Records

    @Transactional(readOnly = true)
    public long countHistory(String ownerId) {

        Long userId = validateOwner(ownerId);

        return chatHistoryRepository
                .countByOwnerId(userId);
    }
}