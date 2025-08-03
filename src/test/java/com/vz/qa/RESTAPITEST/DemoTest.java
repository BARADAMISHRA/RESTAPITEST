package com.vz.qa.RESTAPITEST;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class DemoTest {

	
	@Test
	public void test() {
		
		String allPostEndPoint="https://jsonplaceholder.typicode.com/posts";
		
		Response response=RestAssured.given().contentType("application/json")
		.when().get(allPostEndPoint);
	
		System.out.println("status code is "+response.getStatusCode());
		
		System.out.println("content type is "+response.getContentType());
		
//		JSONArray allpostData=new JSONArray(response.asString());
//		
//		for(int i=0;i<allpostData.length();i++) {
//			
//			JSONObject postdata=allpostData.getJSONObject(i);
//			
//			System.out.println(postdata.get("userId"));
//			
//			System.out.println(postdata.get("id"));
//			System.out.println(postdata.get("title"));
//			System.out.println(postdata.get("body"));
//		}
//	
		JsonPath path=new JsonPath(response.asString());
		System.out.println(path.getString("[0].id"));
	}

	
	@Test
	public void getPostById() {
		
		String endPoint="https://jsonplaceholder.typicode.com/posts/{id}";
		
	Response response=	RestAssured.given().contentType("application/json")
		.pathParam("id", 1).when().get(endPoint);
	
	System.out.println(response.asPrettyString());
		
	JSONObject obj= new JSONObject(response.asString());
	
	System.out.println(obj.get("body"));
	}

	
	@Test 
	public void getComments() {
		
		String commentsEndPoint="https://jsonplaceholder.typicode.com/posts/{id}/comments";
		
	Response response=	RestAssured.given().contentType(ContentType.JSON)
		.pathParam("id", 2)
		.when()
		.get(commentsEndPoint);
	
	JSONArray array= new JSONArray(response.asString());

	for(int i=0;i<array.length();i++) {
		
		JSONObject comment= array.getJSONObject(i);
		
		System.out.println(comment.get("email"));
	}
	}
}
