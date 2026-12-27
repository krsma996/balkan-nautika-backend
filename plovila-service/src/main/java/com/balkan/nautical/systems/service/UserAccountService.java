package com.balkan.nautical.systems.service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import com.balkan.nautical.systems.model.UserAccount;
import com.balkan.nautical.systems.utils.RoleTypes;

import jakarta.validation.constraints.NotNull;

public interface UserAccountService {

	
	
	
	UserAccount save(@NotNull UserAccount userToSave);
	
	void syncRoles(UserAccount account, Set<RoleTypes> targetRoles);
	
	List<UserAccount> findAll();
	
	UserAccount getById(@NotNull Long id);
	
	void delete (@NotNull Long id);
	
	boolean existsById(Long id);
	
	void update(UserAccount toUpdate);
	
	public Optional<UserAccount> findByKeycloakId(String keycloakId);
	 
	
}
