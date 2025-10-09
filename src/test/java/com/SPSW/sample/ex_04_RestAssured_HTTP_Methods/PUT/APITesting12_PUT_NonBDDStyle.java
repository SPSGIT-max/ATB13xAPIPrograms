package com.SPSW.sample.ex_04_RestAssured_HTTP_Methods.PUT;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class APITesting12_PUT_NonBDDStyle {
    RequestSpecification r;
    Response rs;
    ValidatableResponse vrs;
    String payload ="{\n" +
            "    \"firstname\" : \"Suresh\",\n" +
            "    \"lastname\" : \"Brown\",\n" +
            "    \"totalprice\" : 111,\n" +
            "    \"depositpaid\" : true,\n" +
            "    \"bookingdates\" : {\n" +
            "        \"checkin\" : \"2018-01-01\",\n" +
            "        \"checkout\" : \"2019-01-01\"\n" +
            "    },\n" +
            "    \"additionalneeds\" : \"Breakfast\"\n" +
            "}";
    String bookingId="202";
    String token ="44dfa2f23c956a3";

    @Test
    public void PUTNonBDDStyle()
    {
        r= RestAssured.given();
        r.baseUri("https://restful-booker.herokuapp.com");
        r.basePath("/booking/"+bookingId);
        r.contentType(ContentType.JSON);
        //r.header("Cookie","Token="+token);
        r.cookie("Token", token);
        r.body(payload).log().all();

        rs=r.when().log().all().put();

        vrs=rs.then().log().all();
        vrs.statusCode(200);

    }
}
