package com.practicing_for_restapi.Lab002;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class L1_post_createtoken {

    RequestSpecification requestSpecification;
    Response response;
    ValidatableResponse validatableResponse;
String payload ="{\n" +
        "    \"username\" : \"admin\",\n" +
        "    \"password\" : \"password123\"\n" +
        "}";
    @Test
    public void test_post_token(){
        System.out.println("these is request->precondition");

        requestSpecification = RestAssured.given();
        requestSpecification.baseUri("https://restful-booker.herokuapp.com");
        requestSpecification.basePath("/auth");
        requestSpecification.log().all();
        requestSpecification.header("Content-Type", "application/json");
        requestSpecification.body(payload);

        System.out.println("response->Action");

        response =requestSpecification.when().log().all().post();
        System.out.println("response output:->"+response.asString());

        System.out.println("validated response->Validation");

        validatableResponse=response.then().log().all().statusCode(200);
    }

}
