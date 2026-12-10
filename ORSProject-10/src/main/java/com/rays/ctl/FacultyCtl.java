package com.rays.ctl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rays.common.BaseCtl;
import com.rays.common.DropDownList;
import com.rays.common.ORSResponse;
import com.rays.dto.CollegeDTO;
import com.rays.dto.CourseDTO;
import com.rays.dto.FacultyDTO;
import com.rays.dto.SubjectDTO;
import com.rays.form.FacultyForm;
import com.rays.service.CollegeServiceImpl;
import com.rays.service.CourseServiceImpl;
import com.rays.service.FacultyServiceInt;
import com.rays.service.SubjectServiceImpl;

@RestController
@RequestMapping(value="Faculty")
public class FacultyCtl extends BaseCtl<FacultyForm,FacultyDTO,FacultyServiceInt> {
	@Autowired
	CourseServiceImpl courseService;
	
	@Autowired
	SubjectServiceImpl subjectService;
	
	@Autowired
	CollegeServiceImpl collegeService;
	
	@GetMapping("preload")
	public ORSResponse preload() {
		ORSResponse res = new ORSResponse(true);
		CourseDTO courseDto = new CourseDTO();
		// dto.setStatus(RoleDTO.ACTIVE);
		List<DropDownList> courseList = courseService.search(courseDto, userContext);
		res.addResult("courseList", courseList);
		
		SubjectDTO subjectDto = new SubjectDTO();
		// dto.setStatus(RoleDTO.ACTIVE);
		List<DropDownList> subjectList = subjectService.search(subjectDto, userContext);
		res.addResult("subjectList", subjectList);
		
		CollegeDTO collegeDto = new CollegeDTO();
		// dto.setStatus(RoleDTO.ACTIVE);
		List<DropDownList> collegeList = collegeService.search(collegeDto, userContext);
		res.addResult("collegeList", collegeList);
		
		return res;
		
	}

}
