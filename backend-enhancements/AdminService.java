package com.loiane.spring_rag;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class AdminService {

    private final UserRepository userRepository;

    private final ChatHistoryRepository chatHistoryRepository;

    private final JdbcTemplate jdbcTemplate;

    public AdminService(
            UserRepository userRepository,
            ChatHistoryRepository chatHistoryRepository,
            JdbcTemplate jdbcTemplate) {

        this.userRepository = userRepository;

        this.chatHistoryRepository = chatHistoryRepository;

        this.jdbcTemplate = jdbcTemplate;
    }

    // Get Admin Dashboard Statistics

    @Transactional(readOnly = true)
    public AdminDashboardDto getDashboardStatistics() {

        long totalUsers = userRepository.count();

        long activeUsers =
                userRepository.countByEnabledTrue();

        long disabledUsers =
                userRepository.countByEnabledFalse();

        long totalAdmins =
                userRepository.countByRole(Role.ADMIN);

        long totalNormalUsers =
                userRepository.countByRole(Role.USER);

        long totalDocuments = countDocuments();

        long totalChatRecords =
                chatHistoryRepository.count();

        return new AdminDashboardDto(

                totalUsers,

                activeUsers,

                disabledUsers,

                totalAdmins,

                totalNormalUsers,

                totalDocuments,

                totalChatRecords
        );
    }

    // Count Unique Uploaded Documents

    private long countDocuments() {

        String sql = """
                SELECT COUNT(DISTINCT metadata ->> 'documentId')
                FROM vector_store
                WHERE metadata ->> 'documentId' IS NOT NULL
                AND metadata ->> 'ownerId' IS NOT NULL
                """;

        Long count = jdbcTemplate.queryForObject(
                sql,
                Long.class
        );

        return count == null ? 0 : count;
    }

    // Get All Registered Users

    @Transactional(readOnly = true)
    public List<AdminUserDto> getAllUsers() {

        return userRepository
                .findAllByOrderByCreatedAtDesc()
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    // Get Specific User

    @Transactional(readOnly = true)
    public AdminUserDto getUserById(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "User not found"
                        )
                );

        return convertToDto(user);
    }

    // Enable or Disable User Account

    @Transactional
    public AdminUserDto updateUserStatus(
            Long userId,
            boolean enabled,
            Long adminId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "User not found"
                        )
                );

        // Prevent admin from disabling own account

        if (userId.equals(adminId) && !enabled) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "You cannot disable your own account"
            );
        }

        // Protect administrator accounts

        if (user.getRole() == Role.ADMIN) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Administrator accounts cannot be modified"
            );
        }

        user.setEnabled(enabled);

        User updatedUser = userRepository.save(user);

        return convertToDto(updatedUser);
    }

    // Convert User Entity to Safe DTO

    private AdminUserDto convertToDto(User user) {

        return new AdminUserDto(

                user.getId(),

                user.getName(),

                user.getEmail(),

                user.getRole(),

                user.isEnabled(),

                user.getCreatedAt()
        );
    }
}