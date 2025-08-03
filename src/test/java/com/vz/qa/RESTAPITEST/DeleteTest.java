package com.vz.qa.RESTAPITEST;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class DeleteTest {
	
	
	@Test
	public void deleteTest() {
		
		String endPoint="https://jsonplaceholder.typicode.com/posts/{id}";
		
		
		Response response=RestAssured.given().contentType(ContentType.JSON)
		.pathParam("id", 1)
		.when()
		.delete(endPoint);
		
		System.out.println(response.asPrettyString());
		
		System.out.print(response.getStatusCode());
		
		JSONObject obj= new JSONObject(response.asString());
		
		if (obj.isEmpty()) {
			
		Assert.assertTrue(true);
		}else {
			System.out.println("delete fail");
		}
		
	}

}
