package com.balkan.nautical.systems.web;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.RestController;

import com.balkan.nautical.systems.dto.UserAccountRecordDTO;
import com.balkan.nautical.systems.service.KeycloakUserSynchronizationService;
import com.balkan.nautical.systems.service.UserAccountService;
import com.balkan.nautical.systems.web.api.UserApi;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;





@RestController
@RequiredArgsConstructor
public class UserController implements UserApi {
	
	private final UserAccountService userService;
	private final KeycloakUserSynchronizationService keycloakUserSynchronizationService;
	

	@Override
	public ResponseEntity<UserAccountRecordDTO> create(@AuthenticationPrincipal Jwt jwt) {
	    return ResponseEntity.ok(keycloakUserSynchronizationService.synchronize());
	}


	@Override
	public ResponseEntity<UserAccountRecordDTO> update(Long id, @Valid UserAccountRecordDTO request) {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public ResponseEntity<Void> delete(Long id) {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public ResponseEntity<Void> synchronize() {
		// TODO Auto-generated method stub
		return null;
	}

}
