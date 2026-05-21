package com.api.Test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.base.AuthService;

import io.restassured.response.Response;

public class ForgotPasswordTest {
	
	@Test(description = "This is forgot password test")
	public void forgotPasswordTest() {

	    AuthService authService = new AuthService();

	    Response res = authService.forgotPassword("satya@yopmail.com");

	    System.out.println(res.asPrettyString());

	    String message = res.jsonPath().getString("message");

	    Assert.assertEquals(
	            message,
	            "If your email exists in our system, you will receive reset instructions."
	    );
	}
}