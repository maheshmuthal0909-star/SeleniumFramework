package com.selenium.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.selenium.base.BaseTest;
import com.selenium.utils.ConfigReader;
import com.selenium.utils.LoggerUtil;

public class GoogleTest extends BaseTest {

    @Test
    public void verifyGoogleTitle() throws InterruptedException {

        LoggerUtil.logger.info(
                "Opening Google URL");

        BaseTest.getDriver().get(
                ConfigReader.getProperty("url"));
        Thread.sleep(10000);
        String title =
                BaseTest.getDriver().getTitle();

        LoggerUtil.logger.info(
                "Page Title : " + title);

        System.out.println(
                "Title : " + title);

        Assert.assertTrue(
                title.contains("OrangeHRM"));

        LoggerUtil.logger.info(
                "OrangeHRM Title Validation Passed");
    }
}