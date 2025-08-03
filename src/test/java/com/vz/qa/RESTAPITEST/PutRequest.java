package com.vz.qa.RESTAPITEST;

import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PutRequest {
	
	public String title=null;
	
	@Test
	public void doAUpdate() {
		
		String endPoint="https://jsonplaceholder.typicode.com/posts/{id}";
		
		   String body="""
		    		{

	  
	    "title": " a post updataed ",
	    "body": "This is my test updated "
	  }
		    		""";
		   
		   
		 Response response=  RestAssured.given().contentType(ContentType.JSON)
		   .pathParam("id", 1)
		   .body(body)
		   .when()
		   .put(endPoint);
		 
		 System.out.println(response.asPrettyString());
		 System.out.println("status code is "+response.getStatusCode());
		 
		 JSONObject obj= new JSONObject(response.asString());
		title= obj.get("title").toString();
		
		System.out.println("title is "+title);
		 
	}

}
