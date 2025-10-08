package com.SPSW.sample.ex_03_TestNG_AllureReport;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class APITesting_Lab07_TestCase {
    String pincode;
    //Valid Input 110001
    @Test
    public void Test_TC1_Valid_Pincode(){
        pincode = "110001";
        RestAssured.given()
                .baseUri("https://api.zippopotam.us/")
                .basePath("/N/" + pincode)
                .when().log().all()
                .get()
                .then().log().all()
                .statusCode(200);
    }
    @Test
    //Invalid '@'
    public void Test_TC2_InValid_Pincode()
    {
        pincode = "@";
        RestAssured.given()
                .baseUri("https://api.zippopotam.us/")
                .basePath("/N" + pincode)
                .when().log().all()
                .get()
                .then().log().all()
                .statusCode(200);
    }
    @Test
    //Invalid ' '
    public void Test_TC3_InValid_Pincode()
    {
        pincode = " ";
        RestAssured.given()
                .baseUri("https://api.zippopotam.us/")
                .basePath("/N" + pincode)
                .when().log().all()
                .get()
                .then().log().all()
                .statusCode(200);
    }

}
