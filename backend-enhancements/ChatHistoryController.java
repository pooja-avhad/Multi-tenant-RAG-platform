package com.loiane.spring_rag;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/history")
@CrossOrigin(origins = "http://localhost:4200")
public class ChatHistoryController {

    private final ChatHistoryService chatHistoryService;

    public ChatHistoryController(
            ChatHistoryService chatHistoryService) {

        this.chatHistoryService = chatHistoryService;
    }

    // Create New Conversation ID

    @PostMapping("/new")
    public ResponseEntity<Map<String, String>> newConversation(
            @AuthenticationPrincipal Jwt jwt) {

        String conversationId =
                chatHistoryService.createConversationId();

        return ResponseEntity.ok(
                Map.of("conversationId", conversationId)
        );
    }

    // Get All Chat History of Logged-in User

    @GetMapping
    public ResponseEntity<List<ChatHistory>> getAllHistory(
            @AuthenticationPrincipal Jwt jwt) {

        String ownerId = jwt.getSubject();

        List<ChatHistory> history =
                chatHistoryService.getAllHistory(ownerId);

        return ResponseEntity.ok(history);
    }

    // Get Specific Conversation

    @GetMapping("/{conversationId}")
    public ResponseEntity<List<ChatHistory>> getConversation(
            @PathVariable String conversationId,
            @AuthenticationPrincipal Jwt jwt) {

        String ownerId = jwt.getSubject();

        List<ChatHistory> conversation =
                chatHistoryService.getConversation(
                        ownerId,
                        conversationId
                );

        if (conversation.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(conversation);
    }

    // Delete Specific Conversation

    @DeleteMapping("/{conversationId}")
    public ResponseEntity<Map<String, String>> deleteConversation(
            @PathVariable String conversationId,
            @AuthenticationPrincipal Jwt jwt) {

        String ownerId = jwt.getSubject();

        boolean deleted =
                chatHistoryService.deleteConversation(
                        ownerId,
                        conversationId
                );

        if (!deleted) {

            return ResponseEntity.status(404).body(
                    Map.of(
                            "message",
                            "Conversation not found"
                    )
            );
        }

        return ResponseEntity.ok(
                Map.of(
                        "message",
                        "Conversation deleted successfully"
                )
        );
    }

    // Get Total Chat Records

    @GetMapping("/count")
    public ResponseEntity<Map<String, Long>> countHistory(
            @AuthenticationPrincipal Jwt jwt) {

        String ownerId = jwt.getSubject();

        long count =
                chatHistoryService.countHistory(ownerId);

        return ResponseEntity.ok(
                Map.of("count", count)
        );
    }

    // Handle Invalid Requests

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleError(
            IllegalArgumentException exception) {

        return ResponseEntity.badRequest().body(
                Map.of(
                        "message",
                        "Invalid request"
                )
        );
    }
}
