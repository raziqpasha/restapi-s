package com.practicing_for_restapi.Lab003_testng;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class grouping_testng {
    @BeforeTest()
    public void getoken(){
        System.out.println("get token");
        System.out.println("get booking id");

    }

    @Test(groups = {"smoke"},priority = 1)
    public void get_bookingid(){
        System.out.println("get request");

    }

    @Test(groups = {"sanity","regression","sanity"},priority = 2)
    public void test_put(){
        System.out.println("put request");

    }

    @Test(groups = {"sanity"},priority=3)
    public void test_patch(){
        System.out.println("patch request");

    }
    @Test(groups = {"sanity"},priority = 4)
    public void test_delete(){
        System.out.println("delete request");

    }

    @AfterTest
    public void close(){
        System.out.println("close the booking");

    }

}
