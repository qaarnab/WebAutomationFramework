package com.arnab.tests;

import com.arnab.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SmokeTest extends BaseTest {

    @Test(groups = {"smoke"})
    public void verifyTitle()
    {
        String title = driver.getCurrentUrl();
        System.out.println("tittle is ---->"+title);
        //Assert.assertEquals(title, "Login");
        Assert.assertFalse(title.isEmpty());
    }
}
