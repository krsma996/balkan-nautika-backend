package com.balkan.nautical.systems.dao.impl;

import org.springframework.stereotype.Repository;

import com.balkan.nautical.systems.dao.custom.RoleDaoCustom;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class RoleDaoImpl implements RoleDaoCustom {
 
	private final EntityManager entityManager;
	
	
}
