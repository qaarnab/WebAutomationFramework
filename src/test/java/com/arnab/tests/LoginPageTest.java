package com.arnab.tests;

import com.arnab.base.BaseTest;
import com.arnab.pages.LoginPage;
import org.testng.annotations.Test;

public class LoginPageTest extends BaseTest {
    @Test(groups = {"login"})
    public void LoginPageTest()
    {
        LoginPage loginPage = new LoginPage();
        loginPage.signin("admin", "admin"); // will call jenkin vault or csv

    }
}
