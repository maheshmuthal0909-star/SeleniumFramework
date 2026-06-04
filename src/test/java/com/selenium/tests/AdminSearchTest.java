package com.selenium.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.selenium.base.BaseTest;
import com.selenium.pages.AdminPage;
import com.selenium.utils.LoggerUtil;
import com.selenium.utils.WaitUtils;

public class AdminSearchTest extends BaseTest {

    @Test
    public void verifyAdminSearch() {

        LoggerUtil.logger.info(
                "Logging into OrangeHRM");

        loginToOrangeHRM();

        AdminPage adminPage =
                new AdminPage(
                        getDriver());

        LoggerUtil.logger.info(
                "Navigating to Admin Page");

        adminPage.clickAdmin();

        WaitUtils.waitForSeconds(2);

        LoggerUtil.logger.info(
                "Clicking Add Button");

        adminPage.clickAddButton();

        WaitUtils.waitForSeconds(10);

        Assert.assertTrue(
                getDriver()
                        .getCurrentUrl()
                        .contains("admin"));

        LoggerUtil.logger.info(
                "Add User Page Opened Successfully");
    }
}