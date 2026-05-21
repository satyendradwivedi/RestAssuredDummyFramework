package com.api.Test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.models.request.LoginRequest;

import static io.restassured.RestAssured.*;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class LoginTestModified3 {
	
	@Test(description = "This is login test")
	
	public void loginTest() {
		
		
		LoginRequest loginRequest = new LoginRequest("Satyendra", "AMxwzF9234");
		
		AuthService authService = new AuthService();
		Response res = authService.login(loginRequest);
		
		System.out.println(res.asPrettyString());
	
	

}
}