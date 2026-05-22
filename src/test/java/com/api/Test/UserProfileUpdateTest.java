package com.api.Test;

import org.testng.annotations.Test;


import com.api.base.AuthService;
import com.api.base.UserProfile;
import com.api.models.request.LoginRequest;
import com.api.models.request.ProfileRequest;
import com.api.models.request.ProfileRequest.Builder;
import com.api.models.response.LoginResponse;
import com.api.models.response.UserProfileResponse;

import io.restassured.response.Response;

public class UserProfileUpdateTest {
	
	
	@Test(description = "This is user profile update test")
	
	public void testUpdateUserProfile() {
		// Step 1: Login and get token
		
		AuthService authService = new AuthService();
		Response response=authService.login(new LoginRequest("satyendra", "AMxwzF9234"));
	LoginResponse loginresponse=	response.as(LoginResponse.class);
	
	UserProfile userProfile = new UserProfile();
	Response res=userProfile.getUserProfile(loginresponse.getToken());
	UserProfileResponse usres=res.as(UserProfileResponse.class);
	System.out.println("User ID: " + usres.getId());
	
	// Step 2: Update user profile details
	ProfileRequest updateRequest = new ProfileRequest.Builder()
		.setFirstName("raju")
		.setLastName("Yadav")
		.setEmail("satya@yopmail.com")
	    .setMobileNumber("1234567890")
	    .build();
	

	Response response2=userProfile.updateUserProfile(loginresponse.getToken(), updateRequest);
	
	System.out.println(response2.asPrettyString());
		
		
		
	}	

}
