package com.SPSW.sample.ex_04_RestAssured_HTTP_Methods.DELETE;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class APITesting14_Delete_NonBDDStyle {
    RequestSpecification r;
    Response rs;
    ValidatableResponse vrs;
    String payload ="{\n" +
            "    \"firstname\" : \"James\",\n" +
            "    \"lastname\" : \"Brown\"\n" +
            "}";
    String bookingId="202";
    String token ="0b9fc15979e8c7e";

    @Test
    public void PUTNonBDDStyle()
    {
        r= RestAssured.given();
        r.baseUri("https://restful-booker.herokuapp.com");
        r.basePath("/booking/"+bookingId);
        r.contentType(ContentType.JSON);
        //r.header("Cookie","Token="+token);
        r.cookie("Token", token);
        r.log().all();

        rs=r.when().log().all().delete();

        vrs=rs.then().log().all();
        vrs.statusCode(201);

    }
}
