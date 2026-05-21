package com.api.base;

import java.util.HashMap;

import com.api.models.request.LoginRequest;

import io.restassured.response.Response;

public class AuthService extends BaseService {

	// Login API Endpoint
	private static final String BASE_PATH = "/api/auth/";
	
	

	// Method to perform login
	public 	Response login(LoginRequest payload) {
		

		return postRequest(payload, BASE_PATH + "login");
		//System.out.println(response.asPrettyString());
	}
	
	// Method to perform signup (if needed)
	
	public Response signup(Object payload) {
		return postRequest(payload, BASE_PATH + "signup");
	}
	
	
	public Response forgotPassword(String email) {
		HashMap<String, String> emailPayload = new HashMap<String,String>();
		emailPayload.put("email", email);
		return postRequest(emailPayload, BASE_PATH + "forgot-password");
		
	}

	

}
