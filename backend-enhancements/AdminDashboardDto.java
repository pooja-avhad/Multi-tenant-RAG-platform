package com.loiane.spring_rag;

public record AdminDashboardDto(

        long totalUsers,

        long activeUsers,

        long disabledUsers,

        long totalAdmins,

        long totalNormalUsers,

        long totalDocuments,

        long totalChatRecords

) {
}