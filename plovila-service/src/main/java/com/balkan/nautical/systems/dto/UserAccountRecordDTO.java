package com.balkan.nautical.systems.dto;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Set;

import org.springframework.validation.annotation.Validated;

import com.balkan.nautical.systems.utils.RoleTypes;

import io.swagger.v3.oas.annotations.media.Schema;


@Schema(description = "Main User Account Record DTO")
@Validated
public record UserAccountRecordDTO(
		String keycloackId,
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
