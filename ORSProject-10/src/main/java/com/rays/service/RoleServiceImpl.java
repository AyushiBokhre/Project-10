package com.rays.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rays.common.BaseServiceImpl;
import com.rays.common.UserContext;
import com.rays.dao.RoleDAOInt;
import com.rays.dto.RoleDTO;

@Service
@Transactional
public class RoleServiceImpl extends BaseServiceImpl<RoleDTO, RoleDAOInt> implements RoleServiceInt {
	
	public RoleDTO findByUniqueKey(String attribute, String val, UserContext userContext) {
		RoleDTO dto = baseDao.findByUniqueKey(attribute, val, userContext);
		return dto;
	}

}
