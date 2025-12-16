package com.restaurant.entity;

public class UserDTO {

    private final String userName;

    public UserDTO(String username) {
        this.userName = username;
    }

	public String getUserName() {
		return userName;
	}
 
}