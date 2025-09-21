package com.practicing_for_restapi.Lab003_testng;

import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;

public class DEPENDONMETHOD_TESTNG {

    @Test
    public void serverstarted(){
        System.out.println("server is started now");
Assert.assertTrue(true);
    }

    @Test(dependsOnMethods = "test2")
    public void test1(){
        System.out.println("method1");
        Assert.assertTrue(true);

    }

    @Test
    public void test2(){
        System.out.println("method2");
        Assert.assertTrue(true);
    }



}
