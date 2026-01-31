package tests;

import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;
import java.util.Map;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GetAndPostExamples {
//@Test
	public void testGet() {
	given()
    .baseUri("https://reqres.in")
    .accept(ContentType.JSON)
    .header("x-api-key", "reqres_302a0682ed99451ab85eaf25121054a9")
    .header("User-Agent", "RestAssured-TestNG")
.when()
    .get("/api/users?page=2")
.then()
    .log().all()
    .statusCode(200)
    .body("data[0].first_name", equalTo("Michael"))
    .body("data.first_name", hasItems("Michael", "Lindsay"));
	}
@Test
public void testPost() {
//	Map<String, Object> map = new HashMap<String, Object>();
//	map.put("name", "Ghada");
//	map.put("job", "teacher");
//	System.out.println(map);
//	JSONObject request = new JSONObject(map);
	
	//OR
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
	post("/api/users").
	then().
	statusCode(201).
	log().all();
	
	
	
}
}
