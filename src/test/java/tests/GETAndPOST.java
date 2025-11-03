package tests;

import org.json.JSONObject;
import org.testng.annotations.*;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class GETAndPOST {
	
//	@Test
//	public void testGET() {
//		 baseURI = "https://reqres.in/api";
//		 
//		 given().get("/users?page=2").then().statusCode(200).
//		 body("data[4].first_name",equalTo("George")).
//		 body("data.first_name",hasItems("George","Rachel"));
//		 
//	}
	
	@Test
	public void TestPost() {
		
//		Map<String,Object> map =new HashMap<String, Object>();
//		map.put("name","Preeti");
//		System.out.println(map);	
		
		JSONObject req = new JSONObject();
		req.put("name", "John");
		req.put("job", "QA");

		System.out.println(req.toString()); 
		
		baseURI="https://reqres.in/api/users";
		
		given().header("Content-Type","application/json").contentType(ContentType.JSON).accept(ContentType.JSON)
		.body(req.toString()).when().post("/users").then().statusCode(201).log().all();

		
	}


}
