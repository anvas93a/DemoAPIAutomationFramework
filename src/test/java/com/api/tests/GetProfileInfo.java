package com.api.tests;

import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.base.UserProfileManagementService;
import com.api.model.response.LoginResponse;
import com.api.model.response.UserProfileResponse;
import com.api.models.request.LoginRequest;

import io.restassured.response.Response;

public class GetProfileInfo {
	@Test()
	public void getProfileInfo() {
	
		AuthService authService=new AuthService();
		Response response=authService.login(new LoginRequest("anvas", "Tharika@1996"));
		LoginResponse loginResponse=response.as(LoginResponse.class);
		
		UserProfileManagementService userProfileManagementService=new UserProfileManagementService();
		response = userProfileManagementService.getProfile(loginResponse.getToken());
		UserProfileResponse userProfileResponse= response.as(UserProfileResponse.class);
		System.out.println(userProfileResponse.getUsername());
	}
}
