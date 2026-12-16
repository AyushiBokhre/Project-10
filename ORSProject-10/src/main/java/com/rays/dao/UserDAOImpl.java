package com.rays.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.rays.common.BaseDAOImpl;
import com.rays.common.UserContext;
import com.rays.dto.RoleDTO;
import com.rays.dto.UserDTO;

@Repository
public class UserDAOImpl extends BaseDAOImpl<UserDTO> implements UserDAOInt {
	@Autowired
	public RoleDAOInt roleDao;

	@Autowired
	public AttachmentDAO attachmentDao;


	@Override
	public Class<UserDTO> getDTOClass() {
		return UserDTO.class;
	}

	@Override
	protected List<Predicate> getWhereClause(UserDTO dto, CriteriaBuilder builder, Root<UserDTO> qRoot) {
		List<Predicate> whereClause = new ArrayList<Predicate>();

		if (dto.getFirstName() != null && dto.getFirstName().length() > 0) {
			whereClause.add(builder.like(qRoot.get("firstName"), dto.getFirstName() + "%"));
		}

		if (dto.getLoginId() != null && dto.getLoginId().length() > 0) {
			whereClause.add(builder.like(qRoot.get("loginId"), dto.getLastLogin() + "%"));
		}
		if (dto.getRoleId() != null && dto.getRoleId() > 0) {
			whereClause.add(builder.equal(qRoot.get("roleId"), dto.getRoleId()));
		}
		return whereClause;
	}

	@Override
	protected void populate(UserDTO dto, UserContext userContext) {
		if (dto.getRoleId() != null && dto.getRoleId() > 0) {
			RoleDTO roleDto = roleDao.findByPK(dto.getRoleId(), userContext);
			dto.setRoleName(roleDto.getName());
		}
		if (dto.getId() != null && dto.getId() > 0) {
			UserDTO userData = findByPK(dto.getId(), userContext);
			dto.setLastLogin(userData.getLastLogin());
		}
		if (dto.getId() != null && dto.getId() > 0) {
			UserDTO userData = findByPK(dto.getId(),userContext);
			dto.setImageId(userData.getImageId());
		}
	}
}
