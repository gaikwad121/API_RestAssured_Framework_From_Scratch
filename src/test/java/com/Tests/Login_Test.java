package com.Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Login_Test {

	@Test(description="Verify if Api is working")
	public void Login_Api_Test() {
		RestAssured.baseURI="http://64.227.160.186:8080";
	RequestSpecification x = RestAssured.given();
	RequestSpecification y = x.header("Content-Type", "application/json");
	RequestSpecification z=y.body("{\"username\": \"jyoti2025\",\"password\": \"Jyoti@123\"}");
	Response responce = z.post("/api/auth/login");
	System.out.println(responce.asPrettyString());
	Assert.assertEquals(responce.getStatusCode(), 200);
	}
}
