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
import com.rays.dto.MarksheetDTO;
import com.rays.dto.StudentDTO;
import com.rays.dto.SubjectDTO;
import com.rays.form.MarksheetForm;
import com.rays.service.MarksheetServiceInt;
import com.rays.service.StudentServiceImpl;

@RestController
@RequestMapping(value="Marksheet")
public class MarksheetCtl extends BaseCtl<MarksheetForm, MarksheetDTO, MarksheetServiceInt> {
	@Autowired
	StudentServiceImpl studentService;
	
	@GetMapping("preload")
	public ORSResponse preload() {
		ORSResponse res = new ORSResponse(true);
		StudentDTO courseDto = new StudentDTO();
		// dto.setStatus(RoleDTO.ACTIVE);
		List<DropDownList> studentList = studentService.search(courseDto, userContext);
		res.addResult("studentList", studentList);
		
		
		
		return res;
		
	}
}
