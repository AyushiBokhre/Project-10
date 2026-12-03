package com.rays.ctl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rays.common.BaseCtl;
import com.rays.common.ORSResponse;
import com.rays.common.UserContext;
import com.rays.dto.RoleDTO;
import com.rays.form.RoleForm;
import com.rays.service.RoleServiceInt;

@RestController
@RequestMapping(value = "Role")
public class RoleCtl extends BaseCtl<RoleForm, RoleDTO, RoleServiceInt> {

	@Autowired
	private RoleServiceInt service;

	@PostMapping("add")
	public ORSResponse add(@RequestBody RoleForm form, UserContext userContext) {

		ORSResponse res = new ORSResponse();

		RoleDTO dto = (RoleDTO) form.getDto();

		System.out.println("Name: " + dto.getName());
		System.out.println("Description: " + dto.getDescription());
		service.add(dto, userContext);

		res.setSuccess(true);
		res.addData(dto);
		res.addMessage("Role added successfully");

		return res;
	}

	@PostMapping("update")
	public ORSResponse update(@RequestBody RoleForm form, UserContext userContext) {

		ORSResponse res = new ORSResponse();

		RoleDTO dto = (RoleDTO) form.getDto();

//		System.out.println("Name: " + dto.getName());
//		System.out.println("Description: " + dto.getDescription());
		service.update(dto, userContext);

		res.setSuccess(true);
		res.addData(dto);
		res.addMessage("Role updated successfully");

		return res;
	}

//	@Autowired
//	private RoleService service;
//
//	@PostMapping("save")
//	public ORSResponse save(@RequestBody @Valid RoleForm form, BindingResult bindingResult) {
//
//		ORSResponse res = new ORSResponse();
//
//		res = validate(bindingResult);
//		if (res.isSuccess() == false) {
//			return res;
//		}
//
//		RoleDTO dto = (RoleDTO) form.getDto();
//
//		if (dto.getId() != null && dto.getId() > 0) {
//			service.update(dto);
//			res.addMessage("role updated successfully");
//			res.ad dData(dto);
//		} else {
//			service.add(dto);
//			res.addMessage("role added successfully");
//			res.addData(dto);
//		}
//
//		return res;
//
//	}
//
//	@GetMapping("delete/{ids}")
//	public ORSResponse delete(@PathVariable long[] ids) {
//
//		ORSResponse res = new ORSResponse();
//
//		for (long id : ids) {
//			service.delete(id);
//			res.setSuccess(true);
//			res.addMessage("record deleted successfully");
//		}
//
//		return res;
//
//	}
//
//	@GetMapping("get/{id}")
//	public ORSResponse findByPk(@PathVariable long id) {
//
//		ORSResponse res = new ORSResponse();
//
//		RoleDTO dto = service.findByPk(id);
//
//		if (dto != null) {
//			res.addData(dto);
//			res.setSuccess(true);
//		} else {
//			res.addMessage("record not found");
//		}
//
//		return res;
//
//	}
//	
//	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST }, value = "/search/{pageNo}")
//	public ORSResponse search(@RequestBody RoleForm form, @PathVariable int pageNo) {
//		ORSResponse res = new ORSResponse();
//
//		int pageSize = 5;
//
//		RoleDTO dto = (RoleDTO) form.getDto();
//
//		List<RoleDTO> list = service.search(dto, pageNo, pageSize);
//
//		if (list != null) {
//			res.addData(list);
//			res.setSuccess(true);
//		} else {
//			res.addMessage("record not found");
//		}
//
//		return res;
//
//	}

}