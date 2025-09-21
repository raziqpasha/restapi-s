package com.practicing_for_restapi.Lab002;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class L1_delete_booking {

    RequestSpecification requestSpecification;
    Response response;
    ValidatableResponse validatableResponse;

    @Test
    public void test_delete_book(){
        System.out.println("these is request->precondition");

        requestSpecification = RestAssured.given();
        requestSpecification.baseUri("https://restful-booker.herokuapp.com");
        requestSpecification.basePath("/booking/2122");
        requestSpecification.log().all();
        requestSpecification.header("Content-Type", "application/json");
        requestSpecification.header("Cookie","token:2a6747d95608ed4");

        System.out.println("response->Action");

        response =requestSpecification.when().log().all().delete();
        System.out.println("response output:->"+response.asString());

        System.out.println("validated response->Validation");

        validatableResponse=response.then().log().all().statusCode(201);
    }
}
