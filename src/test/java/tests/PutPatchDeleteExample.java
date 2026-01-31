package tests;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class PutPatchDeleteExample {
	@Test
	public void testPut() {

		JSONObject request = new JSONObject();
		request.put("name", "Ghada");
		request.put("job", "teacher");
		
		System.out.println(request.toJSONString());
		
		baseURI = "https://reqres.in";
		given()
		.contentType(ContentType.JSON)   
		 .accept(ContentType.JSON)
		    .header("x-api-key", "reqres_302a0682ed99451ab85eaf25121054a9")
		    .header("User-Agent", "RestAssured-TestNG").
		body(request.toJSONString()).
		when().
		put("/api/users/2").
		then().
		statusCode(200).
		log().all();
			
	}
	@Test
	public void testPatch() {

		JSONObject request = new JSONObject();
		request.put("name", "Ghada");
		request.put("job", "teacher");
		
		System.out.println(request.toJSONString());
		
		baseURI = "https://reqres.in";
		given()
		.contentType(ContentType.JSON)   

		 .accept(ContentType.JSON)
		    .header("x-api-key", "reqres_302a0682ed99451ab85eaf25121054a9")
		    .header("User-Agent", "RestAssured-TestNG").
		body(request.toJSONString()).
		when().
		patch("/api/users/2").
		then().
		statusCode(200).
		log().all();
		
	}
	@Test
	public void testDelete() {

		baseURI = "https://reqres.in";
		given()
		.contentType(ContentType.JSON)   

		 .accept(ContentType.JSON)
		    .header("x-api-key", "reqres_302a0682ed99451ab85eaf25121054a9")
		    .header("User-Agent", "RestAssured-TestNG").
		when().
		delete("/api/users/2").
		then().
		statusCode(204).
		log().all();
		
		
		
	}
}
