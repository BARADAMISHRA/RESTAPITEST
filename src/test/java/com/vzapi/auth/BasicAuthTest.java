package com.vzapi.auth;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class BasicAuthTest {

	String token=null;
	@Test
	public void test() {

		String endPoint = "https://httpbin.org/basic-auth/username/password";

		Response response = RestAssured.given().contentType(ContentType.JSON).auth().basic("username", "password")
				.when().get(endPoint);

		System.out.println(response.asPrettyString());

		JSONObject object = new JSONObject(response.asPrettyString());

		String data = object.get("authenticated").toString();
		Assert.assertEquals(new Boolean(data), true);

	}

	
	@Test
	public void apiKeyTest() {
		String loginPayload = """
					       		{

				"email": "eve.holt@reqres.in",
				 "password": "barada"

				   }
					       		""";

		Response loginResponse = RestAssured.given().
				header("Content-Type", "application/json").
				header("x-api-key","reqres-free-v1").
				body(loginPayload)
				.when().post("https://reqres.in/api/login");

		loginResponse.prettyPrint();
		
		JSONObject object= new JSONObject(loginResponse.asPrettyString());
		 token=object.getString("token");
		System.out.println("token is "+token );

	}
	
	
	@Test
	public void bearerTest() {
		
		String endPoint="https://reqres.in/api/users/2";
		 token="QpwL5tke4Pnpja7X4";
		 
	Response response=	 RestAssured.given().
			header("x-api-key","reqres-free-v1").
			header("Authorization","Bearer "+token)
		 .when()
		 .get(endPoint);
	
	System.out.println(response.prettyPrint());
	JSONObject object= new JSONObject(response.asPrettyString());
	
	JSONObject  data= object.getJSONObject("data");
	String email=data.getString("email");
	
	System.out.println(email);

	}
}
