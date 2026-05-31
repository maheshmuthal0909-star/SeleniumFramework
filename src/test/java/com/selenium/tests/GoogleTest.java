package com.selenium.tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.selenium.base.BaseTest;
import com.selenium.factory.DriverFactory;
import com.selenium.listeners.RetryAnalyzer;
import com.selenium.pages.GooglePage;
import com.selenium.utils.ConfigReader;
import com.selenium.utils.LoggerUtil;

public class GoogleTest extends BaseTest {
//added by mahesh
    @Parameters("browser")
    @BeforeMethod
    public void setup(@Optional("chrome") String browser) {

        DriverFactory.initializeDriver(browser);
    }

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void verifyGoogleTitle() {

        LoggerUtil.logger.info("Opening Google URL");

        BaseTest.getDriver().get(
                ConfigReader.getProperty("url"));

        GooglePage googlePage =
                new GooglePage(BaseTest.getDriver());

        String title = googlePage.getPageTitle();

        LoggerUtil.logger.info(
                "Page Title : " + title);

        System.out.println("Title : " + title);

        Assert.assertTrue(
                title.contains("Google"));

        LoggerUtil.logger.info(
                "Google Title Validation Passed");
    }

    @AfterMethod
    public void tearDown() {

        DriverFactory.quitDriver();
    }
}