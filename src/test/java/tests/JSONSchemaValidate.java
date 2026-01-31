package tests;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static  io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
public class JSONSchemaValidate {
	
	@Test
	 public void testGet() {

        given()
            .baseUri("https://reqres.in")
            .contentType(ContentType.JSON)   

       	 .accept(ContentType.JSON)
       	    .header("x-api-key", "reqres_302a0682ed99451ab85eaf25121054a9")
       	    .header("User-Agent", "RestAssured-TestNG").
        when()
            .get("/api/users?page=2")
        .then()
            .statusCode(200)
            .body(matchesJsonSchemaInClasspath("schema.json"))
            .log().all();
    }
}
