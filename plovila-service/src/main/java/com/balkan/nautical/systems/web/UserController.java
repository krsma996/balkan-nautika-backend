package com.balkan.nautical.systems.web;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.RestController;

import com.balkan.nautical.systems.dto.UserAccountRecordDTO;
import com.balkan.nautical.systems.service.UserAccountService;
import com.balkan.nautical.systems.web.api.UserApi;

import lombok.RequiredArgsConstructor;





@RestController
@RequiredArgsConstructor
public class UserController implements UserApi {
	
	private final UserAccountService userService;
	

	@Override
	public ResponseEntity<UserAccountRecordDTO> create(@AuthenticationPrincipal Jwt jwt) {
	    return ResponseEntity.ok(userService.syncCurrentUser());
	}

}
