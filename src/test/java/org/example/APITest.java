package org.example;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class APITest {

    @Test
    public void getPost_Status200_CheckId() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        given()
                .when()
                .get("/posts/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("userId", equalTo(1));
    }@Test
    public void createPost_Status201_CheckResponse() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        given()
                .header("Content-Type", "application/json")
                .body("{\"title\":\"foo\",\"body\":\"bar\",\"userId\":1}")
                .when()
                .post("/posts")
                .then()
                .statusCode(201)
                .body("id", notNullValue());
    }
    @Test
    public void updatePost_Status200_CheckBody() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        given()
                .header("Content-Type", "application/json")
                .body("{\"id\":1,\"title\":\"updated\",\"body\":\"updated body\",\"userId\":1}")
                .when()
                .put("/posts/1")
                .then()
                .statusCode(200)
                .body("title", equalTo("updated"))
                .body("body", equalTo("updated body"));
    }   @Test
    public void deletePost_Status200_EmptyBody() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        when()
                .delete("/posts/1")
                .then()
                .statusCode(200);
    }
}