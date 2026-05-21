package com.api.base;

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

}
