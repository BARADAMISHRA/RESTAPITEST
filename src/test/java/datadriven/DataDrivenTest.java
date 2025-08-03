package datadriven;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class DataDrivenTest {

	@Test(dataProvider = "postdata")
	public void createPost(int id,String title,String text) {

		String endPoint = "https://jsonplaceholder.typicode.com/posts";

		String body = """
				   		{

				  "id": "{{id}}",
				  "title": "{{title}}",
				  "body": "{{text}}"
			        	}
				   		""";
		
		body=body.replace("{{id}}", String.valueOf(id))
				.replace("{{title}}", title)
				.replace("{{text}}", text);

	Response response=	RestAssured.given()
		.contentType(ContentType.JSON)
		.body(body)
		.when()
		.post(endPoint);
	
	System.out.println(response.asString());
	}
	
	
	@DataProvider(name="postdata")
	public Object[][] getPostData(){
		
		
		return new Object[][]
				{
			
			{102,"1st data ","1st body"},
			{103,"2nd data","2nd body"},
			{104,"3rd data","3rd body"}
			
			
				};	}

}
