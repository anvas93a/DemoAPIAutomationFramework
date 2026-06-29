package com.api.tests;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.model.response.LoginResponse;
import com.api.models.request.LoginRequest;

import io.restassured.response.Response;
@Listeners(com.api.listeners.TestListener.class)
public class LoginAPITest3 {
	
	@Test(description = "Validate the login")
	public void loginTest() {
		LoginRequest loginRequest=new LoginRequest("anvas", "Tharika@1996");
		AuthService authService=new AuthService();
		Response response=authService.login(loginRequest);
		LoginResponse loginResponse=response.as(LoginResponse.class);
		
		System.out.println(loginResponse.getToken());
		System.out.println(loginResponse.getEmail());
		System.out.println(loginResponse.getId());
		System.out.println(loginResponse.getType());
		System.out.println(loginResponse.getUsername());
	}
}
