package com.balkan.nautical.systems.service;

import java.time.Instant;
import java.util.Collection;
import java.util.Set;

import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

import com.balkan.nautical.systems.dto.KeycloakIdentity;
import com.balkan.nautical.systems.utils.RoleTypes;




public interface SecurityService {

	Set<RoleTypes> fromKeycloakRoles(Collection<String> keycloakRoles);
	
	String getLogedInUser();
	
	JwtAuthenticationToken getAuthenticationToken();
	
	KeycloakIdentity getCurrentIdentity();
	
	Instant resolveAuthTime(Jwt jwt);
	
	Set<String> resolveRealmRoles(Jwt jwt);
	
	
	 

}
