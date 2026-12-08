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
import com.rays.dto.CollegeDTO;
import com.rays.dto.StudentDTO;

@Repository
public class StudentDAOImpl extends BaseDAOImpl<StudentDTO> implements StudentDAOInt {
	@Autowired
	CollegeDAOInt collegeDao;

	public void populate(StudentDTO dto, UserContext userContext) {
		if (dto.getCollegeId() > 0) {
			CollegeDTO collegeDto = collegeDao.findByPK(dto.getCollegeId(), userContext);
			dto.setCollegeName(collegeDto.getName());
		}
	}

	@Override
	public Class<StudentDTO> getDTOClass() {
		return StudentDTO.class;
	}

	@Override
	protected List<Predicate> getWhereClause(StudentDTO dto, CriteriaBuilder builder, Root<StudentDTO> qRoot) {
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
