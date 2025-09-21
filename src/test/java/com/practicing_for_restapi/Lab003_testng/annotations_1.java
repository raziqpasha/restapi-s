package com.practicing_for_restapi.Lab003_testng;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class annotations_1 {

    @BeforeTest()
    public void getoken(){
        System.out.println("get token");
        System.out.println("get booking id");

    }

    @Test(priority = 5)
    public void get_bookingid(){
        System.out.println("get request");

    }

    @Test(priority = 9)
    public void test_put(){
        System.out.println("put request");

    }

    @Test(priority = 4)
    public void test_patch(){
        System.out.println("patch request");

    }
    @Test(priority = 2)
    public void test_delete(){
        System.out.println("delete request");

    }

    @AfterTest
    public void close(){
        System.out.println("close the booking");

    }

}
