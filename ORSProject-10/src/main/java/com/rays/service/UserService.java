//package com.rays.service;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Propagation;
//import org.springframework.transaction.annotation.Transactional;
//
//import com.rays.dao.UserDAO;
//import com.rays.dto.UserDTO;
//
//@Service
//@Transactional
//public class UserService {
//	
//	@Autowired
//	private UserDAO userDAO;
//	
//	@Transactional(propagation = Propagation.REQUIRED)
//	public long add(UserDTO dto) {
////		UserDTO existDto = findByLogin(dto.getLogin());
////		if (existDto != null) {
////		    throw new RuntimeException("login already exists");
////		}
//
//		return userDAO.add(dto);
//	}
//
//	@Transactional(propagation = Propagation.REQUIRED)
//	public void update(UserDTO dto) {
////		UserDTO existDto = findByLogin(dto.getLogin());
////
////		if (existDto != null && existDto.getId() != dto.getId()) {
////			throw new RuntimeException("loginId is already exist");
////		}
//
//		userDAO.update(dto);
//	}
//
//	@Transactional(propagation = Propagation.REQUIRED)
//	public void delete(long id) {
//		userDAO.delete(id);
//	}
//
//	@Transactional(readOnly = true)
//	public UserDTO findByPk(long id) {
//		return userDAO.findByPk(id);
//	}
//
//	@Transactional(readOnly = true)
//	public long save(UserDTO dto) {
//		if (dto.getId() > 0) {
//			userDAO.update(dto);
//		} else {
//			userDAO.add(dto);
//		}
//		return dto.getId();
//	}
//	
//	@Transactional(readOnly = true)
//	public List<UserDTO> search(UserDTO dto, int pageNo, int pageSize) {
//		return userDAO.search(dto, pageNo, pageSize);
//	}
//
//	@Transactional(readOnly = true)
//	public UserDTO findByLogin(String login) {
//		return userDAO.findByUniqueKey("login", login);
//	}
//
//	@Transactional(readOnly = true)
//	public UserDTO authenticate(String login, String password) {
//
//		UserDTO dto = findByLogin(login);
//
//		if (dto != null && dto.getPassword().equals(password)) {
//			return dto;
//		}
//
//		return null;
//
//	}
//	
//
//}
