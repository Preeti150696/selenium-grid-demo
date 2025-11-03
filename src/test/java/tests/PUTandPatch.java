package tests;

import org.json.JSONObject;
import org.testng.annotations.*;

import static io.restassured.RestAssured.*;
public class PUTandPatch {
	
	@Test
	public void Putt() {
		
		JSONObject req=new JSONObject();
		req.put("name", "Priti");
		
		System.out.println(req.toString());
		
		
		baseURI="https://reqres.in/api/users/2";
		 given().body(req.toString()).when().put("/users/2").then().statusCode(200).log().all();
		
	}
	
		
		@Test
		public void Patchh() {
			
			JSONObject req=new JSONObject();
			req.put("name", "Priti");
			
			System.out.println(req.toString());
			
			
			baseURI="https://reqres.in/api/users/2";
			 given().body(req.toString()).when().patch("/users/2").then().statusCode(200).log().all();
			
		}
		
//		@Test
//		public void Del() {
//			
//			
//			
//			baseURI="https://reqres.in/api/users/2";
//			when().delete("/api/users/2").then().statusCode(204).log().all();
//			
//		}

}
