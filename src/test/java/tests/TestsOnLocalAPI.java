package tests;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;

public class TestsOnLocalAPI {
//@Test
	public void get() {
	baseURI = "http://localhost:3001";
		given().
		get("/users").
		then().
		statusCode(200).
		log().all();
	}
//@Test
public void post() {
	JSONObject request = new JSONObject();
	request.put("firstname", "Nabila");
	request.put("lastname", "Zouaoui");
	request.put("subjectId",1);
	
	baseURI = "http://localhost:3001";
	
		given().
		contentType(ContentType.JSON).
		accept(ContentType.JSON).
		body(request.toJSONString()).
		when().
		post("/users").
		then().
		statusCode(201).
		log().all();
	}

//@Test
public void put() {
	JSONObject request = new JSONObject();
	request.put("firstname", "Bolbol");
	request.put("lastname", "zaza");
	request.put("subjectId",1);
	
	baseURI = "http://localhost:3001/";
	
		given().
		contentType(ContentType.JSON).
		accept(ContentType.JSON).
		body(request.toJSONString()).
		when().
		put("users/9d2f").
		then().
		statusCode(200).
		log().all();
	}
//@Test
public void patch() {
	JSONObject request = new JSONObject();
	request.put("lastname", "zazazaaaaa");
	
	baseURI = "http://localhost:3001/";
	
		given().
		contentType(ContentType.JSON).
		accept(ContentType.JSON).
		body(request.toJSONString()).
		when().
		patch("users/9d2f").
		then().
		statusCode(200).
		log().all();
	}
@Test
public void delete() {

	baseURI = "http://localhost:3001/";

		when().
		delete("users/ce52").
		then().
		statusCode(200).
		log().all();
	}
}
