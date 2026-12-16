package com.rays.common;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


public class BaseServiceImpl<T extends BaseDTO,D extends BaseDAOInt<T>> implements BaseServiceInt<T> {
	
	@Autowired
	protected D baseDao;

	@Override
	@Transactional(readOnly = false)
	public long add(T dto, UserContext userContext) {
		baseDao.add(dto, userContext);
		return dto.getId();
	}

	@Override
	public void update(T dto, UserContext userContext) {
		T oldDto = baseDao.findByPK(dto.getId(), userContext);

		if (oldDto != null) {
			dto.setCreatedBy(oldDto.getCreatedBy());
			dto.setCreatedDatetime(oldDto.getCreatedDatetime());
		}

		baseDao.update(dto, userContext);
		
	}

	@Override
	public long save(T dto, UserContext userContext) {
		Long id = dto.getId();
		if (id != null && id > 0) {
			update(dto, userContext);
		} else {
			id = add(dto, userContext);
		}
		return id;
	}

	@Override
	public T delete(long id, UserContext userContext) {
		T dto = baseDao.findByPK(id, userContext);
		baseDao.delete(dto, userContext);
		return dto;
	}

	@Override
	@Transactional(readOnly = false)
	public T findById(long id, UserContext userContext) {
		T dto= baseDao.findByPK(id, userContext);
		return dto;
	}

	@Override
	@Transactional(readOnly = false)
	public T findByUniqueKey(String attribute, String val, UserContext userContext) {
		T dto= baseDao.findByUniqueKey(attribute, val, userContext);
		return dto;
	}

	@Override
	@Transactional(readOnly = false)
	public List search(T dto, int pageNo, int pageSize, UserContext userContext) {
		List<T> list= baseDao.search(dto, pageNo, pageSize, userContext);
		return list;
	}

	@Override
	@Transactional(readOnly = false)
	public List search(T dto, UserContext userContext) {
		return baseDao.search(dto, userContext);
	}

}
