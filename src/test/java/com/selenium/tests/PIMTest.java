package com.selenium.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.selenium.base.BaseTest;
import com.selenium.pages.DashboardPage;
import com.selenium.pages.PIMPage;
import com.selenium.utils.LoggerUtil;

public class PIMTest extends BaseTest {

    @Test
    public void verifyAddEmployeePage() {

        LoggerUtil.logger.info(
                "Logging into OrangeHRM");

        loginToOrangeHRM();

        DashboardPage dashboardPage =
                new DashboardPage(
                        getDriver());

        LoggerUtil.logger.info(
                "Clicking PIM Menu");

        dashboardPage.clickPIM();

        PIMPage pimPage =
                new PIMPage(
                        getDriver());

        LoggerUtil.logger.info(
                "Clicking Add Employee");

        pimPage.clickAddEmployee();

        Assert.assertTrue(
                getDriver()
                        .getCurrentUrl()
                        .contains("addEmployee"));

        LoggerUtil.logger.info(
                "Add Employee Page Opened Successfully");
    }
}