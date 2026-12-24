package com.balkan.nautical.systems.mapping;

import java.time.Instant;
import java.util.EnumSet;
import java.util.Set;
import java.util.stream.Collectors;
import com.balkan.nautical.systems.dto.KeycloakIdentity;
import com.balkan.nautical.systems.dto.UserAccountRecordDTO;
import com.balkan.nautical.systems.model.Role;
import com.balkan.nautical.systems.model.UserAccount;
import com.balkan.nautical.systems.model.UserInRole;
import com.balkan.nautical.systems.utils.RoleTypes;



public class UserAccountMappingUtils {
	
	public static UserAccount newUserAccount(KeycloakIdentity identity) {
		UserAccount newUser = new UserAccount();
		newUser.setKeycloakId(identity.keycloakId());
		newUser.setActive(Boolean.TRUE);
		newUser.setUsername(identity.username());
		newUser.setEmailAddress(identity.email());
		newUser.setEmailVerified(identity.emailVerified());
		newUser.setFirstName(identity.firstName());
		newUser.setLastName(identity.lastName());

        Instant lastLogin = newUser.getLastLoginAt();

        if (lastLogin == null || identity.authTime().isAfter(lastLogin)) {
        	newUser.setLastLoginAt(identity.authTime());
        }
		return newUser;
	};
	
	
	public static UserInRole newUserInRole (UserAccount account,Role role) {
		UserInRole userInRole = new UserInRole();
		userInRole.setUser(account);
		userInRole.setRole(role);
		return userInRole;
	};
	
	
    public static Set<RoleTypes> toRoleTypes(UserAccount account) {
        return account.getUserInRoles().stream()
                .map(assignment -> assignment.getRole().getType())
                .collect(Collectors.toCollection(() -> EnumSet.noneOf(RoleTypes.class)));
    }
    
    public static UserAccountRecordDTO toUserAccountRecordDTO(UserAccount account) {
        return new UserAccountRecordDTO(
        		account.getKeycloakId(),
                account.getUsername(),
                account.getEmailAddress(),
                account.isEmailVerified(),
                account.getFirstName(),
                account.getLastName(),
                account.getPhone(),
                account.getCity(),
                account.getCountryCode(),
                account.getAvatarUrl(),
                account.getBio(),
                Boolean.TRUE.equals(account.getActive()),
                account.getLastLoginAt(),
                account.getCreatedDate(),
                toRoleTypes(account)
        );
    }
    

    public static void applyKeycloakIdentity(UserAccount account, KeycloakIdentity identity) {
    	account.setUsername(identity.username());
    	account.setEmailAddress(identity.email());
    	account.setEmailVerified(identity.emailVerified());
    	account.setFirstName(identity.firstName());
    	account.setLastName(identity.lastName());
    	
    	Instant lastLogin = account.getLastLoginAt();

    	if (lastLogin == null || identity.authTime().isAfter(lastLogin)) {
    		account.setLastLoginAt(identity.authTime());
    	}
    }
    
    
}