package com.selenium.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.selenium.base.BaseTest;
import com.selenium.pages.DashboardPage;
import com.selenium.utils.LoggerUtil;

public class TimeTest extends BaseTest {

	@Test
	public void verifyTimePage() {

		LoggerUtil.logger.info("Logging into OrangeHRM");

		loginToOrangeHRM();

		DashboardPage dashboardPage = new DashboardPage(getDriver());

		LoggerUtil.logger.info("Clicking Time Menu");

		dashboardPage.clickTime();

		Assert.assertTrue(getDriver().getCurrentUrl().contains("time"));

		LoggerUtil.logger.info("Time Page Opened Successfully");
	}
}