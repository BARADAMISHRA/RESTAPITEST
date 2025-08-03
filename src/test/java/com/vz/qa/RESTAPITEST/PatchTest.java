package com.vz.qa.RESTAPITEST;

import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PatchTest {
	
	
	public String title=null;
	
	@Test
	public void doPatchTest() {
		
		String endPoint="https://jsonplaceholder.typicode.com/posts/{id}";
		
		   String body="""
		    		{
	    "title": " a patch updataed "	    
	  }
		    		""";
		   
	Response response=	RestAssured.given().contentType(ContentType.JSON)
		.pathParam("id", 1)
		.body(body)
		.when()
		.patch(endPoint);
	
	System.out.println(response.asPrettyString());
	
	JSONObject obj= new JSONObject(response.asString());
	
	title=obj.get("title").toString();
	System.out.println(title);
	}

}
