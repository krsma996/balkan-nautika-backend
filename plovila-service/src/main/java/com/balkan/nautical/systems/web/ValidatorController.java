package com.balkan.nautical.systems.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.balkan.nautical.systems.dto.validators.UniqueEmailValidatorRequest;
import com.balkan.nautical.systems.dto.validators.UniqueUsernameValidatorRequest;
import com.balkan.nautical.systems.service.UsernameAndEmailValidator;
import com.balkan.nautical.systems.validation.ValidationResponse;
import com.balkan.nautical.systems.web.api.ValidatorApi;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class ValidatorController implements ValidatorApi {

	private final UsernameAndEmailValidator usernameAndEmailValidator;

	@Override
	public ResponseEntity<ValidationResponse> uniqueUsername(UniqueUsernameValidatorRequest validationRequest) {
		return ResponseEntity.ok(usernameAndEmailValidator.uniqueUsename(validationRequest));
	}

	@Override
	public ResponseEntity<ValidationResponse> uniqueEmail(UniqueEmailValidatorRequest validationRequest) {
		return ResponseEntity.ok(usernameAndEmailValidator.uniqueEmailAdress(validationRequest));
	}

}
