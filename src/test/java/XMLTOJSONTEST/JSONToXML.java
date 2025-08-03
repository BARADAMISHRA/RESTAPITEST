package XMLTOJSONTEST;

import org.json.JSONObject;
import org.json.XML;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;

public class JSONToXML {

    @Test
    public void doAUpdate() {

        String endPoint = "https://jsonplaceholder.typicode.com/posts/{id}";

        String body = """
                {
                  "title": "a post updated",
                  "body": "This is my test updated"
                }
                """;

        // Send PUT request
        Response response = RestAssured.given()
                .contentType(ContentType.JSON)
                .pathParam("id", 1)
                .body(body)
                .when()
                .put(endPoint);

        System.out.println(response.asPrettyString());
        System.out.println("Status code: " + response.getStatusCode());

        // Convert JSON to JSONObject
        JSONObject obj = new JSONObject(response.asString());
        String title = obj.getString("title");
        System.out.println("Title is: " + title);

        // Convert JSON to XML (wrap in root tag)
        String xml = XML.toString(obj,"data");
        System.out.println("Converted XML:\n" + xml);

        // Use XmlPath to validate XML
        XmlPath path = new XmlPath(xml);
        System.out.println("id: " + path.getString("id"));
        System.out.println("title: " + path.getString("title"));
        System.out.println("body: " + path.getString("body"));
    }
}
