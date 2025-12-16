package com.restaurant.entity;

import lombok.Data;
import javax.validation.constraints.NotBlank;

@Data
public class SessionStateDTO {

    @NotBlank(message = "Username is required")
    private String username;

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}
	    
}
