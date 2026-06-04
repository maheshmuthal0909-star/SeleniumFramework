package com.selenium.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.selenium.base.BaseTest;
import com.selenium.pages.LoginPage;
import com.selenium.utils.ConfigReader;
import com.selenium.utils.LoggerUtil;

public class OrangeHRMLoginTest extends BaseTest {

    @Test
    public void verifyLogin() {

        LoggerUtil.logger.info(
                "Opening OrangeHRM Application");

        BaseTest.getDriver().get(
                ConfigReader.getProperty("url"));

        LoginPage loginPage =
                new LoginPage(
                        BaseTest.getDriver());

        loginPage.login(
                "Admin",
                "admin123");

        String currentUrl =
                BaseTest.getDriver()
                        .getCurrentUrl();

        System.out.println(
                "Current URL : "
                        + currentUrl);

        LoggerUtil.logger.info(
                "Current URL : "
                        + currentUrl);

        Assert.assertTrue(
                currentUrl.contains(
                        "dashboard"),
                "Dashboard page is not displayed");

        LoggerUtil.logger.info(
                "Login Successful - Dashboard Displayed");
    }
}