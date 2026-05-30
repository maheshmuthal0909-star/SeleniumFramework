package com.selenium.tests;

import org.testng.annotations.Test;

import com.selenium.utils.DataProviders;

public class ExcelDataTest {

    @Test(dataProvider = "loginData",
          dataProviderClass = DataProviders.class)
    public void loginTest(String username, String password) {

        System.out.println("Username : " + username);
        System.out.println("Password : " + password);
    }
}