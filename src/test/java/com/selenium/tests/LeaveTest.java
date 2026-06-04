package com.selenium.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.selenium.base.BaseTest;
import com.selenium.pages.DashboardPage;
import com.selenium.pages.LeavePage;
import com.selenium.utils.LoggerUtil;

public class LeaveTest extends BaseTest {

	@Test
	public void verifyLeavePage() {
		LoggerUtil.logger.info("Logging into OrangeHRM");

		loginToOrangeHRM();

		DashboardPage dashboardPage = new DashboardPage(getDriver());

		 LoggerUtil.logger.info( "Clicking PIM Menu");

		 dashboardPage.clickLeave();
		 
		 LeavePage leavepage = new LeavePage (getDriver());
		 LoggerUtil.logger.info( "Clicking LeavePage Menu");
		 leavepage.clickleavepage();
		 
		 Assert.assertTrue(
	                getDriver()
	                        .getCurrentUrl()
	                        .contains("leavepage"));
		 
		 LoggerUtil.logger.info(
	                "Leave page Page Opened Successfully");
	}
}