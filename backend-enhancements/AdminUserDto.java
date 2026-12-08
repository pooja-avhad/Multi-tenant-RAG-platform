package com.loiane.spring_rag;

import java.time.LocalDateTime;

public record AdminUserDto(

        Long id,

        String name,

        String email,

        Role role,

        boolean enabled,

        LocalDateTime createdAt

) {
}