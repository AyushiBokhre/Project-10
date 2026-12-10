package com.rays.ctl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rays.common.BaseCtl;
import com.rays.common.DropDownList;
import com.rays.common.ORSResponse;
import com.rays.dto.CourseDTO;
import com.rays.dto.SubjectDTO;
import com.rays.form.SubjectForm;
import com.rays.service.CourseServiceImpl;
import com.rays.service.SubjectServiceInt;

@RestController
@RequestMapping(value="Subject")
public class SubjectCtl extends BaseCtl<SubjectForm, SubjectDTO, SubjectServiceInt> {
	@Autowired
	CourseServiceImpl courseService;
	
	@GetMapping("preload")
	public ORSResponse preload() {
		ORSResponse res = new ORSResponse(true);
		CourseDTO dto = new CourseDTO();
		// dto.setStatus(RoleDTO.ACTIVE);
		List<DropDownList> list = courseService.search(dto, userContext);
		res.addResult("courseList", list);
		return res;
	}


}
