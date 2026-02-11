package com.arnab.dataprovider;

import com.arnab.utils.CSVUtil;
import org.testng.annotations.DataProvider;

public class TestDataProvider {
    @DataProvider(name = "loginData", parallel = true)
    public static Object[][] loginDataProvider() {

        String filePath = System.getProperty("user.dir")
                + "/src/test/resources/testdata/login.csv";

        return CSVUtil.getCSVData(filePath);
    }
}
