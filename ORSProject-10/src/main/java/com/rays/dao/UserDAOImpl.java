package com.rays.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.stereotype.Repository;

import com.rays.common.BaseDAOImpl;
import com.rays.dto.UserDTO;

@Repository
public class UserDAOImpl extends BaseDAOImpl<UserDTO> implements UserDAOInt {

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
		return whereClause;
	}

}
