package com.rays.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.stereotype.Repository;

import com.rays.common.BaseDAOImpl;
import com.rays.dto.CollegeDTO;

@Repository
public class CollegeDAOImpl extends BaseDAOImpl<CollegeDTO> implements CollegeDAOInt {
	
	@Override
	public Class<CollegeDTO> getDTOClass() {
		return CollegeDTO.class;
	}

	@Override
	protected List<Predicate> getWhereClause(CollegeDTO dto, CriteriaBuilder builder, Root<CollegeDTO> qRoot) {
		List<Predicate> whereClause = new ArrayList<Predicate>();
		if (dto != null) {
			if (dto.getName() != null && dto.getName().trim().length() > 0) {
				whereClause.add(builder.like(qRoot.get("name"), dto.getName() + "%"));
			}
			if (dto.getAddress() != null && dto.getAddress().trim().length() > 0) {
				whereClause.add(builder.like(qRoot.get("address"), dto.getAddress() + "%"));
			}
			if (dto.getState() != null && dto.getState().trim().length() > 0) {
				whereClause.add(builder.like(qRoot.get("state"), dto.getState() + "%"));
			}
			if (dto.getCity() != null && dto.getCity().trim().length() > 0) {
				whereClause.add(builder.like(qRoot.get("city"), dto.getCity() + "%"));
			}
			if (dto.getPhoneNo() != null && dto.getPhoneNo().trim().length() > 0) {
				whereClause.add(builder.like(qRoot.get("phoneNo"), dto.getPhoneNo() + "%"));
			}
		}
		return whereClause;
	}

}
