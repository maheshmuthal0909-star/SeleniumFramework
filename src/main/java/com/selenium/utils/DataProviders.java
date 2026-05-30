package com.selenium.utils;

import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {

        return ExcelUtils.getTestData("Login");
    }
}