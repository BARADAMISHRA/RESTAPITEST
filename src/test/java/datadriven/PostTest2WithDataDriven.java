package datadriven;

import java.io.InputStream;
import java.util.List;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PostTest2WithDataDriven {

    @Test(dataProvider = "jsonDataProvider")
    public void createPost(PostPojo user) {
        String endPoint = "https://jsonplaceholder.typicode.com/posts";

        Response response = RestAssured.given()
            .contentType(ContentType.JSON)
            .body(user)
            .when()
            .post(endPoint);

        System.out.println(response.asPrettyString());
    }

    @DataProvider(name = "jsonDataProvider")
    public Object[][] jsonDataProvider() throws Exception {
        ObjectMapper mapper = new ObjectMapper();

        // Adjust path based on where your user.json is located inside src/test/resources
        InputStream is = getClass().getClassLoader().getResourceAsStream("user.json");

        if (is == null) {
            throw new RuntimeException("JSON file not found at path: user.json");
        }

        List<PostPojo> users = mapper.readValue(is, new TypeReference<List<PostPojo>>() {});
        Object[][] data = new Object[users.size()][1];
        for (int i = 0; i < users.size(); i++) {
            data[i][0] = users.get(i);
        }
        return data;
    }
}
