package com.balkan.nautical.systems.service.impl;

import java.util.EnumSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.balkan.nautical.systems.dao.RoleDao;
import com.balkan.nautical.systems.dao.UserDao;
import com.balkan.nautical.systems.mapping.UserAccountMappingUtils;
import com.balkan.nautical.systems.model.Role;
import com.balkan.nautical.systems.model.UserAccount;
import com.balkan.nautical.systems.model.UserInRole;
import com.balkan.nautical.systems.service.SecurityService;
import com.balkan.nautical.systems.service.UserAccountService;
import com.balkan.nautical.systems.utils.RoleTypes;

import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Service
@Log4j2
@RequiredArgsConstructor
public class UserServiceImpl implements UserAccountService {

	private final UserDao userDao;
	private final SecurityService securityService;
	private final RoleDao roleDao;

	@Override
	public List<UserAccount> findAll() {
		log.debug("Getting all users");
		return this.userDao.findAll();
	}

	@Override
	public UserAccount getById(@NotNull Long id) {
		log.debug("Find userby id ", id);
		return this.userDao.findById(id).orElse(null);
	}

	@Override
	public void delete(@NotNull Long id) {
		log.debug("Delete user by id ", id);
		this.userDao.deleteById(id);

	}

	@Override
	public boolean existsById(Long id) {
		return this.userDao.existsById(id);
	}

	@Override
	public void update(UserAccount toUpdate) {
		log.debug("Saving user to database");
		this.userDao.save(toUpdate);
	}

	/**
	 * Diff: briše dodele kojih više nema u tokenu, dodaje nove, a postojeće ne dira
	 * (ostaje originalni created_date dodele). MANDATORY znači da syncRoles može da
	 * se pozove samo unutar postojeće transakcije, inače odmah baca grešku. Tako
	 * niko ne može da je pozove samu i pomisli da je nešto sačuvao.
	 */
	@Override
	@Transactional(propagation = Propagation.MANDATORY)
	public void syncRoles(UserAccount account, Set<RoleTypes> targetRoles) {
		Set<UserInRole> assignments = account.getUserInRoles();

		assignments.removeIf(assignment -> !targetRoles.contains(assignment.getRole().getType()));

		Set<RoleTypes> currentRoles = assignments.stream().map(assignment -> assignment.getRole().getType())
				.collect(Collectors.toCollection(() -> EnumSet.noneOf(RoleTypes.class)));

		List<RoleTypes> missingRoles = targetRoles.stream().filter(role -> !currentRoles.contains(role)).toList();

		if (missingRoles.isEmpty()) {
			return;
		}

		List<Role> roles = roleDao.findAllByTypeIn(missingRoles);

		if (roles.size() != missingRoles.size()) {
			log.warn("Some roles from Keycloak are missing in role table: {}", missingRoles);
		}

		roles.forEach(role -> assignments.add(UserAccountMappingUtils.newUserInRole(account, role)));
	}

	@Override
	@Transactional
	public UserAccount save(@NotNull UserAccount userToSave) {
		log.debug("Saving user with username: {}", userToSave.getUsername());
		return userDao.save(userToSave);
//		log.debug("Saving user with userName: {} " ,userToSave.getUsername());
//		UserAccountMappingUtils.toUserAccountRecordDTO(userDao.save(userToSave));
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<UserAccount> findByKeycloakId(String keycloakId) {
		return userDao.findByKeycloakId(keycloakId);
	}

};