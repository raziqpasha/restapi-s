package com.practicing_for_restapi.Lab002;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class L1_patch_partialupdates {


    RequestSpecification requestSpecification;
    Response response;
    ValidatableResponse validatableResponse;
    String payload ="{\n" +
            "    \"firstname\" : \"raziq\",\n" +
            "    \"lastname\" : \"pasha\",\n" +
            "    \"totalprice\" : 109110,\n" +
            "    \"depositpaid\" : false,\n" +
            "    \"bookingdates\" : {\n" +
            "        \"checkin\" : \"2020-01-01\",\n" +
            "        \"checkout\" : \"2019-01-01\"\n" +
            "    },\n" +
            "    \"additionalneeds\" : \"dinner\"\n" +
            "}";
    @Test
    public void test_patch_partialupdatebooking(){
        System.out.println("these is request->precondition");

        requestSpecification = RestAssured.given();
        requestSpecification.baseUri("https://restful-booker.herokuapp.com");
        requestSpecification.basePath("/booking/2122");
        requestSpecification.log().all();
        requestSpecification.header("Content-Type", "application/json");
        requestSpecification.header("Accpet","application/json");
        requestSpecification.header("Cookie","token=2a6747d95608ed4");
        requestSpecification.body(payload);

        System.out.println("response->Action");

        response =requestSpecification.when().log().all().patch();
        System.out.println("response output:->"+response.asString());

        System.out.println("validated response->Validation");

        validatableResponse=response.then().log().all().statusCode(200);
    }
}
