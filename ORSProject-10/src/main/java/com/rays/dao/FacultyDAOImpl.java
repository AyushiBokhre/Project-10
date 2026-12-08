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
import com.rays.dto.CourseDTO;
import com.rays.dto.FacultyDTO;
import com.rays.dto.SubjectDTO;

@Repository
public class FacultyDAOImpl extends BaseDAOImpl<FacultyDTO> implements FacultyDAOInt {

	@Autowired
	CollegeDAOInt collegeDao;
	@Autowired
	CourseDAOInt courseDao;
	@Autowired
	SubjectDAOInt subjectDao;

	public void populate(FacultyDTO dto, UserContext userContext) {
		if (dto.getCollegeId() > 0) {
			CollegeDTO collegeDto = collegeDao.findByPK(dto.getCollegeId(), userContext);
			dto.setCollegeName(collegeDto.getName());
		}
		if (dto.getCourseId() > 0) {
			CourseDTO courseDto = courseDao.findByPK(dto.getCourseId(), userContext);
			dto.setCourseName(courseDto.getName());
		}

		if (dto.getSubjectId() > 0) {
			SubjectDTO sujectDto = subjectDao.findByPK(dto.getSubjectId(), userContext);
			dto.setSubjectName(sujectDto.getName());
		}

	}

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
