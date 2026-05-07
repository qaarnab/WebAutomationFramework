package com.arnab.tests;

import com.arnab.base.BaseTest;
import com.arnab.pages.icaPage;
import org.testng.annotations.Test;

public class icaPageTest extends BaseTest {
    @Test(groups = {"ica"})
    public void icaPageTest() throws InterruptedException {
        icaPage icaPage = new icaPage();
        icaPage.initiateSignIn();
        icaPage.accessICA();

    }
}
