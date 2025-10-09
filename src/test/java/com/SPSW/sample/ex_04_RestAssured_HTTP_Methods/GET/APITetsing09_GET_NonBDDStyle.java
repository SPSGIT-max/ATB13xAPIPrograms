package com.SPSW.sample.ex_04_RestAssured_HTTP_Methods.GET;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class APITetsing09_GET_NonBDDStyle
{
    RequestSpecification r; //Pre Request - Given
    Response rs;//Making the request - When
    ValidatableResponse vrs;//Post Request - Then
    String pincode;

    @Test
    public void Test_GET_NonBDDRequest()
{
    pincode = "560048";
    r = RestAssured.given();
    r.baseUri("https://api.zippopotam.us");
    r.basePath("/IN/" + pincode);

    rs=r.when().log().all().get();

    vrs=rs.then().log().all();
    vrs.statusCode(200);
}
@Test
    public void Test_GET_NonBDDRequest_Negative()
    {
        pincode = " ";
        r = RestAssured.given();
        r.baseUri("https://api.zippopotam.us");
        r.basePath("/IN/" + pincode);

        rs=r.when().log().all().get();

        vrs=rs.then().log().all();
        vrs.statusCode(200);
    }
}
