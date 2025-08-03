package com.vzapi.schemavalidations;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.matcher.RestAssuredMatchers;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

public class SchemaValidationTest {

	@Test
	public void validateJsonSchema() {
		String endPoint = "https://jsonplaceholder.typicode.com/posts";

		String body = """
				   		{
				  "id": 101,
				  "title": "adding a post ",
				  "body": "This is my test "
				}""";

		RestAssured.given()
				.contentType(ContentType.JSON)
				.body(body)
				.when()
				.post(endPoint)
				.then()
				.statusCode(201)
				.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("user-schema.json"));
	}

  
	@Test
	public void validateXmlSchea() {
	String endPoint="https://www.ecb.europa.eu/stats/eurofxref/eurofxref-daily.xml";
		
		RestAssured.useRelaxedHTTPSValidation();
		RestAssured.given().contentType(ContentType.XML)
		.when()
		.get(endPoint)
		.then().body(RestAssuredMatchers.matchesXsdInClasspath("schema1.xsd"));
		
    
	

	}

}
