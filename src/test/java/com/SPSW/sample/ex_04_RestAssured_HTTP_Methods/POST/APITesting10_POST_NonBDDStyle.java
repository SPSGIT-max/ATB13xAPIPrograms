package com.SPSW.sample.ex_04_RestAssured_HTTP_Methods.POST;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class APITesting10_POST_NonBDDStyle {
    RequestSpecification r;
    Response rs;
    ValidatableResponse vrs;

    @Test
    public void PostToken()
    {
        //URL-https://restful-booker.herokuapp.com/auth, Payload - "username" : "admin",
        //        "password" : "password123", Header - Content-Type:application/json, Auth-NA, Cookies-NA
        //Validate-200, Body Response - Is token generated.
        String Payload="{\n" +
                "        \"username\" : \"admin\",\n" +
                "        \"password\" : \"password123\"\n" +
                "}";
        System.out.println("---------------------Part 1(Pre-Request)--------------------");
        //URL, Headers, Authentication




        r=RestAssured.given();
        r.baseUri("https://restful-booker.herokuapp.com");
        r.basePath("/auth");
        r.contentType(ContentType.JSON);
        r.body(Payload).log().all();

        System.out.println("--------------------Step2----------------- ");
        rs=r.when().log().all().post();

        System.out.println("--------------------Step3----------------- ");
        vrs=rs.then().log().all();
        vrs.statusCode(200);

    }
}
