package com.balkan.nautical.systems.dto;
import java.time.Instant;
import java.util.Set;
import com.balkan.nautical.systems.utils.RoleTypes;

import io.swagger.v3.oas.annotations.media.Schema;


/*
 * @author Nikola Krsmanovic
 * UserController        → samo prosledi poziv
   UserAccountService    → transakcija, retry, upis u bazu
   SecurityService       → SVE što zna za Keycloak/token → vraća KeycloakIdentity
 * 
 * 
 */

@Schema(description = "Keyloack Identity DTO")
public record KeycloakIdentity(
        String keycloakId,
        String username,
        String email,
        boolean emailVerified,
        String firstName,
        String lastName,
        Instant authTime,
        Set<RoleTypes> roles
) {
}