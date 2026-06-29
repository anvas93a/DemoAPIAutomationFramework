package com.api.tests;

import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.models.request.SignUpRequest;

import io.restassured.response.Response;

public class ForgotPasswordTest {
	
	@Test(description = "Forgot Passwod")
	public void forgotPassword() {
		AuthService authService=new AuthService();
		Response response=authService.forgotPassword("anvas.93a@gmail.com");
		System.out.println(response.asPrettyString());
	
	}
}
