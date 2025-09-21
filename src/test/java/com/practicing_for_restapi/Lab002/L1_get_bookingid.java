package com.practicing_for_restapi.Lab002;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class L1_get_bookingid {

    RequestSpecification requestSpecification;
    Response response;
    ValidatableResponse validatableResponse;

    @Test
    public void test_get_id(){
        System.out.println("these is request->precondition");

        requestSpecification = RestAssured.given();
        requestSpecification.baseUri("https://restful-booker.herokuapp.com");
        requestSpecification.basePath("/booking");
        requestSpecification.log().all();
        requestSpecification.header("Content-Type", "application/json");

        System.out.println("response->Action");

        response =requestSpecification.when().log().all().get();
        System.out.println("response output:->"+response.asString());

        System.out.println("validated response->Validation");

        validatableResponse=response.then().log().all().statusCode(200);
    }

}
