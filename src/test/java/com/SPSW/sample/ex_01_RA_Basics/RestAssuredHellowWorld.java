package com.SPSW.sample.ex_01_RA_Basics;

import io.restassured.RestAssured;

public class RestAssuredHellowWorld {
    public static void main(String[] args) {
        RestAssured.given()
                .baseUri("https://restful-booker.herokuapp.com")
                .basePath("/ping")
                .when()
                .get()
                .then()
                .log().all()
                .statusCode(201); // or 200 based on API ping's expected response
    }
}