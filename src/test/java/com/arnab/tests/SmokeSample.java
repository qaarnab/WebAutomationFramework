package com.arnab.tests;

import com.arnab.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;



public class SmokeSample extends BaseTest {

    @Test(groups = {"smoke1"})
    public void verifyTitle()
    {
        String url = driver.getCurrentUrl();
        System.out.println("URL is ---->"+url);
        //Assert.assertEquals(title, "Login");
        Assert.assertFalse(url.isEmpty());
    }
}
