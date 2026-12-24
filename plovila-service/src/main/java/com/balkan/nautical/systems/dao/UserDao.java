package com.balkan.nautical.systems.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.balkan.nautical.systems.dao.custom.UserDaoCustom;
import com.balkan.nautical.systems.model.UserAccount;



/*
 * 
 * @author Nikola Krsmanovic
 *  Basic sql queries
 */


public interface UserDao  extends JpaRepository<UserAccount, Long>,UserDaoCustom {
	
	Optional<UserAccount> findByKeycloakId(String keycloakId);
	
	UserAccount findByFirstName(String firstName);
	
	UserAccount findByEmailAddress(String emailAddress);
	
	

}
