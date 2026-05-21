package com.api.Test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.models.request.SignUpRequest;

import io.restassured.response.Response;

public class SignUpTest {
	
	
	
	@Test(description = "This is signup test")
	
	public void signUpTest() {
		
		// Create a SignUpRequest object with the necessary details
		SignUpRequest signUpRequest = new SignUpRequest.Builder()
				.setUsername("testuser58")
				.setPassword("password12389")
				.setEmail("satu227@yopmail.com")
				.setFirstName("Satu12")
				.setLastName("Yopmail")
				.setMobileNumber("1234567891")
				.build();
		AuthService authService = new AuthService();
	    Response res=	authService.signup(signUpRequest);
		System.out.println(res.asString());
		Assert.assertEquals(res.getStatusCode(), 200);
		

}

}