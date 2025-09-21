package com.practicing_for_restapi.Lab001;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class bdd_style {

    @Test
    public void test_bdd(){
        RestAssured
                .given()
                .baseUri("https://restful-booker.herokuapp.com/ping")
                .log().all()
                .when()
                .get()
                .then()
                .log().all().statusCode(201);
    }
}
