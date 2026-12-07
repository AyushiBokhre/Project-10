package com.rays.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.stereotype.Repository;

import com.rays.common.BaseDAOImpl;
import com.rays.dto.MarksheetDTO;

@Repository
public class MarksheetDAOImpl extends BaseDAOImpl <MarksheetDTO>implements MarksheetDAOInt {

	@Override
	public Class getDTOClass() {
		return MarksheetDTO.class;
	}

	@Override
	protected List getWhereClause(MarksheetDTO dto, CriteriaBuilder builder, Root<MarksheetDTO> qRoot) {
		List<Predicate> whereClause = new ArrayList<Predicate>();
		if (dto != null) {
			if (dto.getRollNo() != null && dto.getRollNo().trim().length() > 0) {
				whereClause.add(builder.like(qRoot.get("rollNo"), dto.getRollNo() + "%"));
			}
			if (dto.getName() != null && dto.getName().trim().length() > 0) {
				whereClause.add(builder.like(qRoot.get("name"), dto.getName() + "%"));
			}
			if (dto.getPhysics() != null && dto.getPhysics() > 0) {
				whereClause.add(builder.like(qRoot.get("physics"), dto.getPhysics() + "%"));
			}
			if (dto.getChemistry() != null && dto.getChemistry() > 0) {
				whereClause.add(builder.like(qRoot.get("chemistry"), dto.getChemistry() + "%"));
			}
			if (dto.getMaths() != null && dto.getMaths() > 0) {
				whereClause.add(builder.like(qRoot.get("maths"), dto.getMaths() + "%"));
			}
		}
		return whereClause;
	}

}
