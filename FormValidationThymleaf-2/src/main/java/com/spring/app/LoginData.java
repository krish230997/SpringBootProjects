package com.spring.app;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

public class LoginData {
	
	@NotBlank(message="Field should be not Empty")
	@Size(min=5,max=10,message="Username length should be between 5-10 characters")
	private String user;
	
	@NotBlank(message="Field should be not Empty")
	private String email;

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "LoginData [user=" + user + ", email=" + email + "]";
	}
	
	

}
