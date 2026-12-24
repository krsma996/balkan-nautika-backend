package com.balkan.nautical.systems.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.balkan.nautical.systems.dto.KeycloakIdentity;
import com.balkan.nautical.systems.dto.UserAccountRecordDTO;
import com.balkan.nautical.systems.mapping.UserAccountMappingUtils;
import com.balkan.nautical.systems.model.UserAccount;
import com.balkan.nautical.systems.service.KeycloakUserSynchronizationService;
import com.balkan.nautical.systems.service.SecurityService;
import com.balkan.nautical.systems.service.UserAccountService;
import com.balkan.nautical.systems.service.UsernameAndEmailValidator;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;



@Service
@Log4j2
@RequiredArgsConstructor
public class KeycloakUserSynchronizationServiceImpl implements KeycloakUserSynchronizationService {

	private final UserAccountService userAccountService;
	private final SecurityService sercuSecurityService;
	private final UsernameAndEmailValidator usernameAndEmailValidator;
	
	
	@Override
	@Transactional
	public UserAccountRecordDTO synchronize() {
		KeycloakIdentity identity  = this.sercuSecurityService.getCurrentIdentity();
		log.debug("Synchronizing user {} from Keycloak.", identity.username());
		UserAccount account = userAccountService.findByKeycloakId(identity.keycloakId())
				.orElseGet(() -> UserAccountMappingUtils.newUserAccount(identity));
		UserAccountMappingUtils.applyKeycloakIdentity(account, identity);
		userAccountService.syncRoles(account, identity.roles());

		return UserAccountMappingUtils.toUserAccountRecordDTO(userAccountService.save(account));
		
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void update(UserAccountRecordDTO toUpdate) {
		// TODO Auto-generated method stub
		
	}
	
	
}
