package com.rays.ctl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rays.common.BaseCtl;
import com.rays.common.DropDownList;
import com.rays.common.ORSResponse;
import com.rays.dto.RoleDTO;
import com.rays.dto.UserDTO;
import com.rays.form.UserForm;
import com.rays.service.RoleServiceImpl;
import com.rays.service.UserServiceImpl;


@RestController
@RequestMapping(value="User")
public class UserCtl extends BaseCtl<UserForm, UserDTO, UserServiceImpl> {
	@Autowired
	RoleServiceImpl roleService;
	
	@GetMapping("preload")
	public ORSResponse preload() {
		ORSResponse res = new ORSResponse(true);
		RoleDTO dto = new RoleDTO();
		// dto.setStatus(RoleDTO.ACTIVE);
		List<DropDownList> list = roleService.search(dto, userContext);
		res.addResult("roleList", list);
		return res;
	}
//	
//	@Autowired
//	private UserService service;
////	
//	@Autowired
//	private AttachmentService attachmentService;
//	
//	@PostMapping("save")
//	public ORSResponse save(@RequestBody @Valid UserForm form, BindingResult bindingResult) {
//
//		ORSResponse res = new ORSResponse();
//
//		res = validate(bindingResult);
//		if (res.isSuccess() == false) {
//			return res;
//		}
//
//		UserDTO dto = (UserDTO) form.getDto();
//
//		if (dto.getId() != null && dto.getId() > 0) {
//			service.update(dto);
//			res.addMessage("user updated successfully");
//			res.addData(dto);
//		} else {
//			service.add(dto);
//			res.addMessage("user added successfully");
//			res.addData(dto);
//		}
//
//		return res;
//
//	}
//
//	@GetMapping("delete/{ids}")
//	public Response delete(@PathVariable long[] ids) {
//
//		Response res = new Response();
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
//	public Response findByPk(@PathVariable long id) {
//
//		Response res = new Response();
//
//		UserDTO dto = service.findByPk(id);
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
//	public ORSResponse search(@RequestBody UserForm form, @PathVariable int pageNo) {
//
//		ORSResponse res = new ORSResponse();
//
//		int pageSize = 5;
//
//		UserDTO dto = (UserDTO) form.getDto();
//
//		List<UserDTO> list = service.search(dto, pageNo, pageSize);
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
//	
//	@PostMapping("findByLogin")
//	public ORSResponse findByLogin(@RequestBody UserForm form) {
//
//		Response res = new Response();
//		UserDTO dto= (UserDTO) form.getDto();
//		dto = service.findByLogin(dto.getLogin());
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
//	@PostMapping("authenticate")
//	public Response authenticate(@RequestBody UserForm form) {
//		Response res = new Response();
//		
//		UserDTO dto= (UserDTO) form.getDto();
//		
//		dto = service.authenticate(dto.getLogin(), dto.getPassword());
//
//		if (dto != null) {
//			res.addData(dto);
//			res.setSuccess(true);
//		} else {
//			res.addMessage("Invalid login or password");
//		}
//
//		return res;
//	}
//	
//	@PostMapping("/profilePic/{userId}")
//	public Response uploadPic(@PathVariable Long userId, @RequestParam("file") MultipartFile file) {
//
//		AttachmentDTO attachmentDto = new AttachmentDTO(file);
//
//		attachmentDto.setDescription("profile pic");
//
//		attachmentDto.setUserId(userId);
//
//		UserDTO userDto = service.findByPk(userId);
//
//		if (userDto.getImageId() != null && userDto.getImageId() > 0) {
//			attachmentDto.setId(userDto.getImageId());
//		}
//
//		Long imageId = attachmentService.save(attachmentDto);
//
//		if (userDto.getImageId() == null) {
//			userDto.setImageId(imageId);
//			service.update(userDto);
//		}
//
//		Response res = new Response();
//
//		res.addResult("imageId", imageId);
//
//		res.setSuccess(true);
//
//		return res;
//	}
//
//	@GetMapping("/profilePic/{userId}")
//	public void downloadPic(@PathVariable Long userId, HttpServletResponse response) {
//		try {
//			UserDTO userDto = service.findByPk(userId);
//			AttachmentDTO attachmentDTO = null;
//			if (userDto != null) {
//				attachmentDTO = attachmentService.findById(userDto.getImageId());
//			}
//			if (attachmentDTO != null) {
//				response.setContentType(attachmentDTO.getType());
//				OutputStream out = response.getOutputStream();
//				out.write(attachmentDTO.getDoc());
//				out.close();
//			} else {
//				response.setContentType("application/json");
//				response.getWriter().write("ERROR: File not found");
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//		}

	}
