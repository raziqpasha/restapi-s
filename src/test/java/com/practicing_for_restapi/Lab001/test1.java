package com.practicing_for_restapi.Lab001;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

import java.util.Scanner;

public class test1 {
    Scanner sc = new Scanner(System.in);

    @Test
    public void one(){
        System.out.println("line1");
      //  System.out.println("Enter the pincode");
        String pin_num = "560045";
                //"560045";
        RestAssured.given()
                .baseUri("https://api.postalpincode.in")
                .basePath("/pincode/" + pin_num)
                .when().get()
                .then().log().all().statusCode(200);
    }

    @Test
    public void two() {
        System.out.println("line2");

        String pin_num1 = "@";
        RestAssured.given()
                .baseUri("https://api.postalpincode.in")
                .basePath("/pincode/" + pin_num1)
                .when().get()
                .then().log().all().statusCode(200);
    }

    @Test
    public void three() {
        System.out.println("line3");
        String pin_num2 = " ";
        RestAssured.given()
                .baseUri("https://api.postalpincode.in")
                .basePath("/pincode/" + pin_num2)
                .when().get()
                .then().log().all().statusCode(200);


    }
}