package com.api.tests;

import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.models.request.SignUpRequest;

import io.restassured.response.Response;

public class AccountCreationTest {
	
	@Test(description = "Account Creation")
	public void createAccountTest() {
		
		SignUpRequest signUpRequest=new SignUpRequest.Builder().userName("tharika").
		email("fgtharika@gmail.com").
		firstName("Tharika").
		lastName("Greg").
		password("Tharika@1996").
		mobileNumber("8191929191").build();
		
		AuthService authService=new AuthService();
		Response response=authService.signup(signUpRequest);
		System.out.println(response.asPrettyString());
	}
}
