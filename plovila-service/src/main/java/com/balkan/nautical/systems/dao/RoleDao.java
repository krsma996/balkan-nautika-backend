package com.balkan.nautical.systems.dao;

import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.balkan.nautical.systems.dao.custom.RoleDaoCustom;
import com.balkan.nautical.systems.model.Role;
import com.balkan.nautical.systems.utils.RoleTypes;



public interface RoleDao  extends JpaRepository<Role,Long>,RoleDaoCustom {
	 List<Role> findAllByTypeIn(Collection<RoleTypes> types);
}
