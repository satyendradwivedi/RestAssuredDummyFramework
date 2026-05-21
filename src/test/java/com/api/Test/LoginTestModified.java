package com.api.Test;

import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class LoginTestModified {
	
	@Test(description = "This is login test")
	
	public void loginTest() {
		
		
		
		
	Response res=given()
			.baseUri("http://64.227.160.186:8080")
			.header("Content-Type", "application/json")
			.body("{\r\n"
			+ "  \"username\": \"satyendra\",\r\n"
			+ "  \"password\": \"AMxwzF9234\"\r\n"
			+ "}")
			.post("/api/auth/login");
	System.out.println(res.asPrettyString());
	Assert.assertEquals(res.getStatusCode(), 200);
	
	

}
}