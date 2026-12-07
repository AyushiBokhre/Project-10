package com.rays.common;

import java.sql.Timestamp;

public class BaseForm<T extends BaseDTO> {
	protected Long id;
	protected String createdBy;
	protected String modifiedBy;
	protected Timestamp createdDatetime;
	protected Timestamp modifiedDatetime;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public Timestamp getCreatedDatetime() {
		return createdDatetime;
	}

	public void setCreatedDatetime(Timestamp createdDatetime) {
		this.createdDatetime = createdDatetime;
	}

	public Timestamp getModifiedDatetime() {
		return modifiedDatetime;
	}

	public void setModifiedDatetime(Timestamp modifiedDatetime) {
		this.modifiedDatetime = modifiedDatetime;
	}

//	public BaseDTO getDto(BaseDTO dto) {
//		dto.setId(id);
//		dto.setCreatedBy(createdBy);
//		dto.setModifiedBy(modifiedBy);
//		dto.setCreatedDatetime(createdDatetime);
//		dto.setModifiedDatetime(modifiedDatetime);
//		return dto;
//		
		
//	}
	
	public BaseDTO getDto() {
		return null;
	}

	public T initDTO(T dto) {
		if (id != null && id > 0) {
			dto.setId(id);
		} else {
			dto.setId(null);
		}
		return dto;
	}


}
