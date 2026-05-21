package com.api.Test;

import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class LoginTest {
	
	@Test(description = "This is login test")
	
	public void loginTest() {
		
		baseURI = "http://64.227.160.186:8080";
		
		RequestSpecification rs=RestAssured.given();
		
		RequestSpecification header=RestAssured.given().header("Content-Type", "application/json");
		
		RequestSpecification body=RestAssured.given().header("Content-Type", "application/json").body("{\r\n"
			+ "  \"username\": \"satyendra\",\r\n"
			+ "  \"password\": \"AMxwzF9234\"\r\n"
			+ "}");
	Response res=RestAssured.given().header("Content-Type", "application/json").body("{\r\n"
			+ "  \"username\": \"satyendra\",\r\n"
			+ "  \"password\": \"AMxwzF9234\"\r\n"
			+ "}").post("/api/auth/login");
	System.out.println(res.asPrettyString());
	Assert.assertEquals(res.getStatusCode(), 200);
	
	

}
}