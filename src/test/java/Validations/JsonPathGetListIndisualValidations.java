package Validations;

import java.util.List;
import java.util.Map;

import org.testng.Assert;

import io.restassured.path.json.JsonPath;

public class JsonPathGetListIndisualValidations {
	
	 @org.testng.annotations.Test
	    public void validateUsers() {
	        String json = """
	        {
	          "users": [
	            { "id": 1, "name": "Alice", "role": "admin" },
	            { "id": 2, "name": "Bob", "role": "user" },
	            { "id": 3, "name": "Charlie", "role": "editor" }
	          ]
	        }
	        """;
	        
	        
	     JsonPath path= new JsonPath(json);
	     
	     List<Map<String,Object>> map= path.getList("users");
//	     
//	     for(Map<String,Object> maps: map) {
//	    	 
//	    	 System.out.println(maps.get("name")+"  "+maps.get("role")+"  "+maps.get("id"));
//	     }
//	        
	     
//	  Assert.assertEquals(map.get(0).get("name").equals("Alice"),true);
//	     Assert.assertEquals(map.get(0).containsKey("role"), true);
	     
//	     Assert.assertEquals(map.size(), 3);
	     
	    boolean hasAdmin=map.stream().anyMatch(e->e.get("role").equals("admin"));
	    
	    Assert.assertTrue(hasAdmin);
	     
	   
	
	 }

}
