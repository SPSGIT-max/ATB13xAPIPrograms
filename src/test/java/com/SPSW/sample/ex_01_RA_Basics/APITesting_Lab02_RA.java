package com.SPSW.sample.ex_01_RA_Basics;

import io.restassured.RestAssured;

import java.util.Scanner;

public class APITesting_Lab02_RA {
    public static void main(String[] args) {
        //Gherkin Syntax
        //Given()->pre-request - URL, Header, Authentication, Body..
        //When() ->HTTP Method - GET, POST, PUT, PATCH, DELETE, OPTION
        //Then() ->Validation -> 200 ok

        //Example: Full URL- https://api.zippopotam.us/IN/560065
        //base Url - https://api.zippopotam.us
        //base path - IN/560016

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the pincode");
        String pincode=sc.next();
        RestAssured.given()

                .baseUri("https://api.zippopotam.us")
                .basePath("IN/"+pincode)
                .when().log().all().get()
                .then().log().all().statusCode(200);

    }
}
