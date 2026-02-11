package com.arnab.tests;

import com.arnab.base.BaseTest;
import com.arnab.dataprovider.TestDataProvider;
import com.arnab.pages.LoginPage;
import org.testng.annotations.Test;


public class LoginPageTestWithCSV extends BaseTest {
    @Test(dataProvider = "loginData",
            dataProviderClass = TestDataProvider.class,
            groups = {"smoke"})
            public  void loginTest(String username, String password) {
                LoginPage loginPage = new LoginPage();
                loginPage.signin(username, password);

    }
}
