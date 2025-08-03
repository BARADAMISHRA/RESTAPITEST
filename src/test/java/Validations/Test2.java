package Validations;

import java.util.List;
import java.util.Map;

import io.restassured.path.json.JsonPath;

public class Test2 {

	
	@org.testng.annotations.Test
	public void doTest() {
		  String json = """
			        {
			          "employees": [
			            { "name": "John", "id": 1 },
			            { "name": "Jane", "id": 2 },
			            { "name": "Alice", "id": 3 }
			          ]
			        }
			        """;
		  
		  
		  JsonPath path=new JsonPath(json);
		  
		  List<String>  emps=path.getList("employees.name");
		  
		  System.out.println(emps);
		  
		  // Get list of all employee maps (each employee is a map)
	        List<Map<String, Object>> employeeList = path.getList("employees");
	        for (Map<String, Object> emp : employeeList) {
	            System.out.println("Name: " + emp.get("name") + ", ID: " + emp.get("id"));
	        }
	}
}
