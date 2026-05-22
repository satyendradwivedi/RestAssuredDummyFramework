package com.api.Test;

import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.base.UserProfile;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;
import com.api.models.response.UserProfileResponse;

import io.restassured.response.Response;

public class UserProfileDetailsTest {
	
	@Test(description = "This is user profile details test")
	
	public void userProfileDetailsTest() {
		
		AuthService authService = new AuthService();
		Response response=authService.login(new LoginRequest("satyendra", "AMxwzF9234"));
		LoginResponse loginresponse=response.as(LoginResponse.class);
		System.out.println(loginresponse.getToken());
		
		
		UserProfile userProfile = new UserProfile();
		Response res = userProfile.getUserProfile(loginresponse.getToken());
		System.out.println(res.asPrettyString());
		UserProfileResponse userprofileresponse=res.as(UserProfileResponse.class);
		System.out.println("User ID: " + userprofileresponse.getId());
	 
	}

}
