package com.SPSW.sample.ex_04_RestAssured_HTTP_Methods.POST;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

public class APITesting11_POST_BDDStyle {
    String payload="{\n" +
            "        \"username\" : \"admin\",\n" +
            "        \"password\" : \"password123\"\n" +
            "}";
    @Test
    public void PostBDDStyle()
    {
        RestAssured.given()
                .baseUri("https://restful-booker.herokuapp.com")
                .basePath("/auth")
                .contentType(ContentType.JSON)
                .body(payload)
                .log().all()
                .when().log().all().post()
                .then().log().all().statusCode(200);

    }

}
