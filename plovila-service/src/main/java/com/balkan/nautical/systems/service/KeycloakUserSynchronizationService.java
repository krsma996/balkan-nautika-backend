package com.balkan.nautical.systems.service;

import com.balkan.nautical.systems.dto.UserAccountRecordDTO;

public interface KeycloakUserSynchronizationService {
	
	UserAccountRecordDTO synchronize();
	
	void delete (Long id);
	
	void update (UserAccountRecordDTO toUpdate);

}
