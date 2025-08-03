package XMLTOJSONTEST;

import org.json.JSONArray;
import org.json.JSONObject;
import org.json.XML;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class XMLtoJson {

	
	@Test
	public void doXMLtoJSON() {
		
		String endPoint="https://www.ecb.europa.eu/stats/eurofxref/eurofxref-daily.xml";
		
		RestAssured.useRelaxedHTTPSValidation();
	Response response=	RestAssured.given().contentType(ContentType.XML)
		.when()
		.get(endPoint);
		
    
	
	JSONObject obj= XML.toJSONObject(response.asString());
	
	
    JSONObject envelope = obj.getJSONObject("gesmes:Envelope");
    JSONObject cube1 = envelope.getJSONObject("Cube");
    JSONObject cube2 = cube1.getJSONObject("Cube");
	
	JSONArray array = cube2.getJSONArray("Cube");
	
	System.out.println(array.length());
	
	
	for (int i = 0; i < array.length(); i++) {
		
		JSONObject currencyObj= array.getJSONObject(i);
		
		System.out.println(currencyObj.get("currency"));
		
		System.out.println(currencyObj.get("rate"));
	}
	
	
	}
}
