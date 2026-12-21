package com.rays.ctl;

import java.io.OutputStream;
import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.rays.common.BaseCtl;
import com.rays.common.ORSResponse;
import com.rays.dto.AttachmentDTO;
import com.rays.dto.RoleDTO;
import com.rays.dto.UserDTO;
import com.rays.form.ChangePasswordForm;
import com.rays.form.MyProfileForm;
import com.rays.form.UserForm;
import com.rays.service.AttachmentService;
import com.rays.service.EmailService;
import com.rays.service.RoleServiceImpl;
import com.rays.service.UserServiceImpl;
import com.rays.service.UserServiceInt;
import com.rays.util.EmailBuilder;
import com.rays.util.EmailMessage;

@RestController
@RequestMapping(value = "User")
public class UserCtl extends BaseCtl<UserForm, UserDTO, UserServiceImpl> {
	@Autowired
	RoleServiceImpl roleService;
	
	@Autowired
	public UserServiceInt userService;
	
	@Autowired
	public EmailService emailService;

	@Autowired
	public AttachmentService attachmentService;

	@GetMapping("preload")
	public ORSResponse preload() {
		ORSResponse res = new ORSResponse(true);
		RoleDTO dto = new RoleDTO();
		// dto.setStatus(RoleDTO.ACTIVE);
		List<RoleDTO> list = roleService.search(dto, userContext);
		res.addResult("roleList", list);
		return res;
	}
//	@Override
//	public ORSResponse deleteMany(String[] ids, String pageNo, UserForm form) {
//		AttachmentDTO dto=attachmentService.de
//		
//		return super.deleteMany(ids, pageNo, form);
//	}

	@PostMapping("/profilePic/{userId}")
	public ORSResponse uploadPic(@PathVariable Long userId, @RequestParam("file") MultipartFile file,
			HttpServletRequest req) {

		AttachmentDTO attachmentDto = new AttachmentDTO(file);

		attachmentDto.setDescription("profile pic");

		attachmentDto.setUserId(userId);

		UserDTO userDto = userService.findById(userId, userContext);

		if (userDto.getImageId() != null && userDto.getImageId() > 0) {

			attachmentDto.setId(userDto.getImageId());

		}

		Long imageId = attachmentService.save(attachmentDto);

		if (userDto.getImageId() == null) {

			userDto.setImageId(imageId);

			userService.update(userDto, userContext);
		}

		ORSResponse res = new ORSResponse();

		res.addResult("imageId", imageId);

		return res;
	}

	@GetMapping("/profilePic/{userId}")
	public @ResponseBody void downloadPic(@PathVariable Long userId, HttpServletResponse response) {

		try {

			UserDTO userDto = userService.findById(userId, userContext);

			AttachmentDTO attachmentDTO = null;

			if (userDto != null) {
				attachmentDTO = attachmentService.findById(userDto.getImageId());
			}

			if (attachmentDTO != null) {
				response.setContentType(attachmentDTO.getType());
				OutputStream out = response.getOutputStream();
				out.write(attachmentDTO.getDoc());
				out.close();
			} else {
				response.getWriter().write("ERROR: File not found");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@PostMapping("myProfile")
	public ORSResponse myProfile(@RequestBody @Valid MyProfileForm form, BindingResult bindingResult) {

		ORSResponse res = validate(bindingResult);

		if (!res.isSuccess()) {
			return res;
		}

		UserDTO dto = baseService.findById(userContext.getUserId(), userContext);
		dto.setFirstName(form.getFirstName());
		dto.setLastName(form.getLastName());
		dto.setDob(form.getDob());
		dto.setPhone(form.getPhone());
		dto.setGender(form.getGender());

		baseService.update(dto, userContext);

		res.setSuccess(true);
		res.addMessage("Your Profile updated successfully..!!");

		return res;
	}

	@PostMapping("changePassword")
	public ORSResponse changePassword(@RequestBody @Valid ChangePasswordForm form, BindingResult bindingResult) {

		ORSResponse res = validate(bindingResult);

		if (!res.isSuccess()) {
			return res;
		}

		UserDTO changedDto = baseService.changePassword(form.getLoginId(), form.getOldPassword(), form.getNewPassword(),
				userContext);

		// Prepare email data
		HashMap<String, String> map = new HashMap<>();

		map.put("firstName", changedDto.getFirstName());
		map.put("lastName", changedDto.getLastName());
		map.put("loginId", changedDto.getLoginId());
		map.put("password", changedDto.getPassword());

		// Generate email content
		String message = EmailBuilder.getChangePasswordMessage(map);
		// Prepare email
		EmailMessage email = new EmailMessage();

		email.setTo(changedDto.getLoginId());
		email.setSubject("Welcome to Rays Technologies");
		email.setMessage(message);
		email.setMessageType(EmailMessage.HTML_MSG);

		if (changedDto == null) {
			res.setSuccess(false);
			res.addMessage("Invalid old password");
			return res;
		}else {

		res.setSuccess(true);
		emailService.sendEmail(email);
		res.addMessage("Password has been changed");
		return res;
		}
	}
}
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
