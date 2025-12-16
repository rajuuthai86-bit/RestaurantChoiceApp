package com.restaurant.entity;

import lombok.Data;
import javax.validation.constraints.NotBlank;

@Data
public class RestaurantDTO {

	@NotBlank(message = "Restaurant name is required")
	private String restrntName;
	
	@NotBlank(message = "Submitted by username is required")
	private String submittedBy;

	public String getRestrntName() {
		return restrntName;
	}

	public void setRestrntName(String restrntName) {
		this.restrntName = restrntName;
	}

	public String getSubmittedBy() {
		return submittedBy;
	}

	public void setSubmittedBy(String submittedBy) {
		this.submittedBy = submittedBy;
	} 
	
	
	
}
