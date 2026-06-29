package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class LoginAPITest {
	
	@Test(description = "Validate the login")
	public void loginTest() {
		
		Response response=given()
				.baseUri("http://64.227.160.186:8080")
				.header("Content-type","application/json")
				.body("{\"username\": \"anvas\",\"password\": \"Tharika@1996\"}")
				.post("/api/auth/login");
		System.out.println(response.asPrettyString());
		
		Assert.assertEquals(response.getStatusCode(), 200);
	}
}
