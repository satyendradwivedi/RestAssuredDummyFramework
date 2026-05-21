package com.api.Test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;

import static io.restassured.RestAssured.*;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class LoginTestModified4 {
	
	@Test(description = "This is login test")
	
	public void loginTest() {
		
		
		LoginRequest loginRequest = new LoginRequest("Satyendra", "AMxwzF9234");
		
		AuthService authService = new AuthService();
		Response res = authService.login(loginRequest);
		LoginResponse loginResponse =res.as(LoginResponse.class);
		
		res.as(LoginResponse.class);//deserialization
		System.out.println(res.asPrettyString());
		System.out.println(loginResponse.getToken());
		System.out.println(loginResponse.getEmail());
		System.out.println(loginResponse.getId());
		System.out.println(loginResponse.getRoles());
		
		Assert.assertEquals(res.getStatusCode(), 200);
		
	
	

}
}