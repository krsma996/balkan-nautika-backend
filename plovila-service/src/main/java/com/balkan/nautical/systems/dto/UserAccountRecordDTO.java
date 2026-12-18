package com.balkan.nautical.systems.dto;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Set;

import com.balkan.nautical.systems.utils.RoleTypes;

import io.swagger.v3.oas.annotations.media.Schema;



@Schema(description = "Main User Account Record DTO")
public record UserAccountRecordDTO(
        String username,
        String email,
        boolean emailVerified,
        String firstName,
        String lastName,
        String phone,
        String city,
        String countryCode,
        String avatarUrl,
        String bio,
        boolean active,
        Instant lastLoginAt,
        LocalDateTime memberSince,
        Set<RoleTypes> roles) {
	
}
