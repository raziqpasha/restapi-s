package com.practicing_for_restapi.Lab002;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class L1_post_createbooking {
    RequestSpecification requestSpecification;
    Response response;
    ValidatableResponse validatableResponse;
String payload="{\n" +
        "    \"firstname\" : \"Jim\",\n" +
        "    \"lastname\" : \"Brown\",\n" +
        "    \"totalprice\" : 111,\n" +
        "    \"depositpaid\" : true,\n" +
        "    \"bookingdates\" : {\n" +
        "        \"checkin\" : \"2018-01-01\",\n" +
        "        \"checkout\" : \"2019-01-01\"\n" +
        "    },\n" +
        "    \"additionalneeds\" : \"Breakfast\"\n" +
        "}";
    @Test
    public void test_create_book(){
        System.out.println("these is request->precondition");

        requestSpecification = RestAssured.given();
        requestSpecification.baseUri("https://restful-booker.herokuapp.com");
        requestSpecification.basePath("/booking");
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
