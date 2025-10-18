package com.Tests;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Login_Test2 {

	@Test(description="Verify if Api is working")
	public void Login_Api_Test() {
		RestAssured.baseURI="http://64.227.160.186:8080";
	
	Response responce = given().baseUri("http://64.227.160.186:8080").header("Content-Type", "application/json").body("{\"username\": \"jyoti2025\",\"password\": \"Jyoti@123\"}").post("/api/auth/login");
	System.out.println(responce.asPrettyString());
	Assert.assertEquals(responce.getStatusCode(), 200);
	
	}
}
