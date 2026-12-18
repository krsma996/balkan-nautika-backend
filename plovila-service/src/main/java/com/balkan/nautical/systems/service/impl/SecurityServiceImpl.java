package com.balkan.nautical.systems.service.impl;

import java.time.Instant;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.InvalidBearerTokenException;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Service;

import com.balkan.nautical.systems.dto.KeycloakIdentity;
import com.balkan.nautical.systems.service.SecurityService;
import com.balkan.nautical.systems.utils.AuthorisationConstants;
import com.balkan.nautical.systems.utils.RoleTypes;

import lombok.RequiredArgsConstructor;



@Service
@RequiredArgsConstructor
public class SecurityServiceImpl implements SecurityService {

	@Override
	public Set<RoleTypes> fromKeycloakRoles(Collection<String> keycloakRoles) {
		return Arrays.stream(RoleTypes.values())
                .filter(role -> keycloakRoles.contains(role.name()))
                .collect(Collectors.toCollection(() -> EnumSet.noneOf(RoleTypes.class)));
	}

	@Override
	public String getLogedInUser() {
		Jwt source = getAuthenticationToken().getToken();
		return source.getClaim(AuthorisationConstants.TOKEN_USERNAME_ATTRIBUTE);
	}

	@Override
    public JwtAuthenticationToken getAuthenticationToken() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication instanceof JwtAuthenticationToken) {
            JwtAuthenticationToken jat = (JwtAuthenticationToken) authentication;
            return jat;
        }
        return null;
    }

	@Override
	public KeycloakIdentity getCurrentIdentity() {
		Jwt jwt = getAuthenticationToken().getToken();
		
		String subject = jwt.getSubject();
		
		if(subject == null || subject.isBlank()) {
			throw new InvalidBearerTokenException("Token does not contain subjcets");
		}
		
		String username = jwt.getClaimAsString(AuthorisationConstants.TOKEN_USERNAME_ATTRIBUTE);
		
		
		 return new KeycloakIdentity(
	                subject,
	                username != null ? username : subject,
	                jwt.getClaimAsString(AuthorisationConstants.TOKEN_EMAIL_ATTRIBUTE),
	                Boolean.TRUE.equals(jwt.getClaimAsBoolean(AuthorisationConstants.TOKEN_EMAIL_VERIFIED_ATTRIBUTE)),
	                jwt.getClaimAsString(AuthorisationConstants.TOKEN_FIRST_NAME_ATTRIBUTE),
	                jwt.getClaimAsString(AuthorisationConstants.TOKEN_LAST_NAME_ATTRIBUTE),
	                resolveAuthTime(jwt),
	                fromKeycloakRoles(resolveRealmRoles(jwt))
	        );
	    };

	@Override
	public Instant resolveAuthTime(Jwt jwt) {
		 Object raw = jwt.getClaims().get(AuthorisationConstants.TOKEN_AUTH_TIME_ATTRIBUTE);
	     return raw instanceof Number seconds ? Instant.ofEpochSecond(seconds.longValue()) : Instant.now();
	};

	@Override
	public Set<String> resolveRealmRoles(Jwt jwt) {
		 Map<String, Object> realmAccess = jwt.getClaimAsMap(AuthorisationConstants.TOKEN_REALM_ACCESS_ATTRIBUTE);

	        if (realmAccess != null && realmAccess.get(AuthorisationConstants.TOKEN_ROLES_ATTRIBUTE) instanceof Collection<?> roles) {
	            return roles.stream().map(Object::toString).collect(Collectors.toUnmodifiableSet());
	        }
	        return Set.of();
	    };
	    
	    
	    

	    
	    
};

