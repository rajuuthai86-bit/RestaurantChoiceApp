package com.restaurant.entity;

import lombok.Data;
import javax.validation.constraints.NotBlank;

@Data
public class PickRestaurantDTO {

	@NotBlank(message = "Username is required")
	private String userName;

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

}
