package com.balkan.nautical.systems.service;

import org.springframework.stereotype.Service;
import com.balkan.nautical.systems.dao.UserDao;
import com.balkan.nautical.systems.dto.validators.UniqueEmailValidatorRequest;
import com.balkan.nautical.systems.dto.validators.UniqueUsernameValidatorRequest;
import com.balkan.nautical.systems.model.UserAccount;
import com.balkan.nautical.systems.validation.ValidationResponse;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsernameAndEmailValidator {

	private final UserDao userDao;

	public ValidationResponse uniqueUsename(UniqueUsernameValidatorRequest uniqueUsernameValidatorRequest) {
		String userName = uniqueUsernameValidatorRequest.getUsername();
		UserAccount user = this.userDao.findByFirstName(userName);
		if (user != null) {
			return ValidationResponse.invalid("Something is fucked up bro");
		}
		return ValidationResponse.valid();
	}

	public ValidationResponse uniqueEmailAdress(UniqueEmailValidatorRequest uniqueEmailValidatorRequest) {
		String email = uniqueEmailValidatorRequest.getEmail();
		UserAccount userEmail = this.userDao.findByEmailAddress(email);
		
		if(userEmail != null) {
			return ValidationResponse.invalid("Something is fucked up bro");
		}
		return ValidationResponse.valid();
	};

}
