package com.rays.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.stereotype.Repository;

import com.rays.common.BaseDAOImpl;
import com.rays.dto.FacultyDTO;

@Repository
public class FacultyDAOImpl extends BaseDAOImpl<FacultyDTO> implements FacultyDAOInt {

	@Override
	public Class getDTOClass() {
		return FacultyDTO.class;
	}

	@Override
	protected List getWhereClause(FacultyDTO dto, CriteriaBuilder builder, Root<FacultyDTO> qRoot) {
		List<Predicate> whereClause = new ArrayList<Predicate>();
		if (dto != null) {
			if (dto.getFirstName() != null && dto.getFirstName().trim().length() > 0) {
				whereClause.add(builder.like(qRoot.get("firstName"), dto.getFirstName() + "%"));
			}
			if (dto.getLastName() != null && dto.getLastName().trim().length() > 0) {
				whereClause.add(builder.like(qRoot.get("lastName"), dto.getLastName() + "%"));
			}
			if (dto.getEmail() != null && dto.getEmail().trim().length() > 0) {
				whereClause.add(builder.like(qRoot.get("emailId"), dto.getEmail() + "%"));
			}
		}
		return whereClause;
	}

}
