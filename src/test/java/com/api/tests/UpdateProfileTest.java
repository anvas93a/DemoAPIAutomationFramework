package com.api.tests;

import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.base.UserProfileManagementService;
import com.api.model.response.LoginResponse;
import com.api.model.response.UserProfileResponse;
import com.api.models.request.LoginRequest;
import com.api.models.request.ProfileRequest;

import io.restassured.response.Response;

public class UpdateProfileTest {

	@Test
	public void updateProfile() {
		AuthService authService=new AuthService();
		Response response= authService.login(new LoginRequest("anvas", "Tharika@1996"));
		LoginResponse loginResponse=response.as(LoginResponse.class);
		System.out.println(loginResponse.getToken());
		System.out.println(response.asPrettyString());
		
		System.out.println("---------------------------");
		UserProfileManagementService userProfileManagementService=new UserProfileManagementService();
		response=userProfileManagementService.getProfile(loginResponse.getToken());
		System.out.println(response.asPrettyString());
		UserProfileResponse userProfileResponse=response.as(UserProfileResponse.class);
		
		System.out.println("---------------------------");
		ProfileRequest profileRequest=new ProfileRequest.Builder().
				firstName("Anvas").
				lastName("28").
				email("anvas.93a@gmail.com").
				mobileNumber("7382832828").build();
		response=userProfileManagementService.updateProfile(loginResponse.getToken(), profileRequest);
		System.out.println(response.asPrettyString());
	}
}
