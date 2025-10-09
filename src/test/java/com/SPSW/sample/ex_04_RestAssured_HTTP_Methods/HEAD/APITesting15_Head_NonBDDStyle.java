package com.SPSW.sample.ex_04_RestAssured_HTTP_Methods.HEAD;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class APITesting15_Head_NonBDDStyle {
    RequestSpecification r;
    Response rs;
    ValidatableResponse vrs;
    String payload ="{\n" +
            "    \"firstname\" : \"James\",\n" +
            "    \"lastname\" : \"Brown\"\n" +
            "}";
    String bookingId="223";
    String token ="033abfce1749bd3";

    @Test
    public void HEADNonBDDStyle()
    {
        r= RestAssured.given();
        r.baseUri("https://restful-booker.herokuapp.com");
        r.basePath("/booking/"+bookingId);
        //r.contentType(ContentType.JSON);
        //r.header("Cookie","Token="+token);
        //r.cookie("Token", token);
        //r.body(payload).log().all();

        rs=r.when().log().all().head();

        vrs=rs.then().log().all();
        vrs.statusCode(200);

    }
}
