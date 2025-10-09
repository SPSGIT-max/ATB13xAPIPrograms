package com.SPSW.sample.ex_04_RestAssured_HTTP_Methods.GET;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class APITetsing08_GET_BDDStyle {
    String pincode;
    @Test
    public void Test_GET_Request()
    {
        pincode = "560048";
        RestAssured.given()
                .baseUri("https://api.zippopotam.us")
                .basePath("/IN/" + pincode)
                .when().log().all()
                .get()
                .then().log().all()
                .statusCode(200);
    }
}
