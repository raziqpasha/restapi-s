package com.practicing_for_restapi.Lab001;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class non_bdd_style {
RequestSpecification requestSpecification;
Response response;
ValidatableResponse validatableResponse;

    @Test
    public void test_nonBDD_positive(){
        String pincode ="560045";
        System.out.println("these is request->precondition");

        requestSpecification = RestAssured.given();
        requestSpecification.baseUri("https://api.zippopotam.us/");
        requestSpecification.basePath("/IN/"+pincode);
        requestSpecification.log().all();

        System.out.println("response->Action");

        response =requestSpecification.when().log().all().get();
        System.out.println("this is response output:_>"+response.asString());

        System.out.println("validated response->Validation");

        validatableResponse=response.then().log().all().statusCode(200);
        System.out.println("here all rs,r,vr is end");
    }

    @Test
    public void test_nonBDD_negative(){
        String pincode =" ";
        System.out.println("these is request->precondition");

        requestSpecification = RestAssured.given();
        requestSpecification.baseUri("https://api.zippopotam.us/");
        requestSpecification.basePath("/IN/"+pincode);
        requestSpecification.log().all();

        System.out.println("response->Action");

        response =requestSpecification.when().log().all().get();
        System.out.println(response.asString());

        System.out.println("validated response->Validation");

        validatableResponse=response.then().log().all().statusCode(200);
    }
}
