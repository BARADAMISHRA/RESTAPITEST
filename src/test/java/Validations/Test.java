package Validations;

import java.util.List;
import java.util.Map;

import io.restassured.path.xml.XmlPath;
import io.restassured.path.xml.config.XmlPathConfig;

public class Test {

	@org.testng.annotations.Test
	public void t1() {

		String xml = """

					<employees>
						  <employee>
						    <name>John</name>
						    <id>1</id>
						  </employee>
						  <employee>
						    <name>Jane</name>
						    <id>2</id>
						  </employee>
				</employees>
										""";

		XmlPath path = new XmlPath(xml);

		List<String> emps = path.getList("employees.employee.name");

		System.out.println(emps);
		List<String> emps1 = path.getList("employees.employee.id");

		System.out.println(emps1);

	}

}
