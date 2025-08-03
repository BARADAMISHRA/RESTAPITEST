package com.vz.qa.RESTAPITEST;

import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreatePost {
	
	
	public String userId=null;
	@Test
	public void test1() {
		
		String endPoint="https://jsonplaceholder.typicode.com/posts";
		
	    String body="""
	    		{

    "id": 101,
    "title": "adding a post ",
    "body": "This is my test "
  }
	    		""";
	    
	  Response response=  RestAssured.given().contentType(ContentType.JSON)
	    .body(body).when().post(endPoint);
	  
	  System.out.println(response.getStatusCode());
	  
	  System.out.println(response.asPrettyString());
	  
	  JSONObject obj= new JSONObject(response.asString());
	  
	  userId=obj.get("id").toString();
	  System.out.println(userId);
	  
	}

}
