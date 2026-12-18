package com.balkan.nautical.systems.service.impl;

import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import com.balkan.nautical.systems.dao.RoleDao;
import com.balkan.nautical.systems.dao.UserDao;
import com.balkan.nautical.systems.dto.KeycloakIdentity;
import com.balkan.nautical.systems.dto.UserAccountRecordDTO;
import com.balkan.nautical.systems.mapping.UserAccountMappingUtils;
import com.balkan.nautical.systems.model.Role;
import com.balkan.nautical.systems.model.UserAccount;
import com.balkan.nautical.systems.model.UserInRole;
import com.balkan.nautical.systems.service.SecurityService;
import com.balkan.nautical.systems.service.UserAccountService;
import com.balkan.nautical.systems.utils.RoleTypes;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;





@Service
@Log4j2
@RequiredArgsConstructor
public class UserServiceImpl implements UserAccountService {

	private final UserDao userDao;
	private final SecurityService securityService;
	private final RoleDao roleDao;
	private final TransactionTemplate transactionTemplate;

	 @Override
	    public UserAccountRecordDTO syncCurrentUser() {
	        KeycloakIdentity identity = securityService.getCurrentIdentity();

	        try {
	            return transactionTemplate.execute(status -> upsert(identity));
	        } catch (DataIntegrityViolationException | OptimisticLockingFailureException ex) {
	            log.debug("Concurrent sync for user {}, retrying once.", identity.keycloakId());
	            return transactionTemplate.execute(status -> upsert(identity));
	        }
	    }

	    private UserAccountRecordDTO upsert(KeycloakIdentity identity) {
	        UserAccount account = userDao.findByKeycloakId(identity.keycloakId())
	                .orElseGet(() -> {
	                    log.info("Creating local account for Keycloak user {}.", identity.username());
	                    return UserAccountMappingUtils.newUserAccount(identity);
	                });

	        UserAccountMappingUtils.newUserAccount(identity);
	        syncRoles(account, identity.roles());

	        UserAccount saved = userDao.saveAndFlush(account);

	        return UserAccountMappingUtils.toUserAccountRecordDTO(saved);
	    }

	    /**
	     * Diff: briše dodele kojih više nema u tokenu, dodaje nove, a postojeće ne dira
	     * (ostaje originalni created_date dodele).
	     */
	    private void syncRoles(UserAccount account, Set<RoleTypes> targetRoles) {
	        Set<UserInRole> assignments = account.getUserInRoles();

	        assignments.removeIf(assignment -> !targetRoles.contains(assignment.getRole().getType()));

	        Set<RoleTypes> currentRoles = assignments.stream()
	                .map(assignment -> assignment.getRole().getType())
	                .collect(Collectors.toCollection(() -> EnumSet.noneOf(RoleTypes.class)));

	        List<RoleTypes> missingRoles = targetRoles.stream()
	                .filter(role -> !currentRoles.contains(role))
	                .toList();

	        if (missingRoles.isEmpty()) {
	            return;
	        }

	        List<Role> roles = roleDao.findAllByTypeIn(missingRoles);

	        if (roles.size() != missingRoles.size()) {
	            log.warn("Some roles from Keycloak are missing in role table: {}", missingRoles);
	        }

	        roles.forEach(role ->
	                assignments.add(UserAccountMappingUtils.newUserInRole(account, role)));
	    }
	};