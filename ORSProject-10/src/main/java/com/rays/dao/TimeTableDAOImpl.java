package com.rays.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.stereotype.Repository;

import com.rays.common.BaseDAOImpl;
import com.rays.dto.TimeTableDTO;

@Repository
public class TimeTableDAOImpl extends BaseDAOImpl<TimeTableDTO> implements TimeTableDAOInt {

	@Override
	public Class getDTOClass() {
		return TimeTableDTO.class;
	}

	@Override
	protected List<Predicate> getWhereClause(TimeTableDTO dto, CriteriaBuilder builder, Root<TimeTableDTO> qRoot) {
		List<Predicate> whereClause = new ArrayList<Predicate>();
		if (dto != null) {
			if (dto.getCourseId() > 0) {
				whereClause.add(builder.equal(qRoot.get("courseId"), dto.getCourseId()));
			}
			if (dto.getSubjectId() > 0) {
				whereClause.add(builder.equal(qRoot.get("subjectId"), dto.getSubjectId()));
			}
			if (dto.getSemester() != null && dto.getSemester().trim().length() > 0) {
				whereClause.add(builder.like(qRoot.get("semester"), dto.getSemester() + "%"));
			}
		}
		return whereClause;
	}

}
