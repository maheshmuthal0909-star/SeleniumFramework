package com.selenium.tests;

import org.testng.annotations.Test;

import com.selenium.base.BaseTest;
import com.selenium.pages.AddAdminPage;
import com.selenium.pages.AdminPage;
import com.selenium.utils.LoggerUtil;
import com.selenium.utils.WaitUtils;

public class AddAdminTest extends BaseTest {

	@Test
	public void verifyAddAdminUser() {

		LoggerUtil.logger.info("Logging into OrangeHRM");

		loginToOrangeHRM();

		AdminPage adminPage = new AdminPage(getDriver());

		LoggerUtil.logger.info("Navigating to Admin Module");

		adminPage.clickAdmin();

		WaitUtils.waitForSeconds(2);

		LoggerUtil.logger.info("Clicking Add Button");

		adminPage.clickAddButton();

		WaitUtils.waitForSeconds(2);

		AddAdminPage addAdminPage = new AddAdminPage(getDriver());

		LoggerUtil.logger.info("Selecting User Role : Admin");

		addAdminPage.selectUserRole("Admin");

		WaitUtils.waitForSeconds(2);

		LoggerUtil.logger.info("Entering Employee Name : Paul Collings");

		addAdminPage.enterEmployeeName("Paul Collings");

		WaitUtils.waitForSeconds(2);

		LoggerUtil.logger.info("Selecting Status : Enabled");

		addAdminPage.selectStatus("Enabled");

		WaitUtils.waitForSeconds(2);

		LoggerUtil.logger.info("Entering Username");

		addAdminPage.enterUsername("mahesh");

		WaitUtils.waitForSeconds(1);

		LoggerUtil.logger.info("Entering Password");

		addAdminPage.enterPassword("Admin@123");

		WaitUtils.waitForSeconds(1);

		LoggerUtil.logger.info("Entering Confirm Password");

		addAdminPage.enterConfirmPassword("Admin@123");

		WaitUtils.waitForSeconds(1);

		LoggerUtil.logger.info("Clicking Save Button");

		addAdminPage.clickSave();

		LoggerUtil.logger.info("Add Admin User Test Completed");
	}
}