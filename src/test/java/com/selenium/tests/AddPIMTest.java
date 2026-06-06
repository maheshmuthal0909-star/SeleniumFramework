package com.selenium.tests;

import org.testng.annotations.Test;

import com.selenium.base.BaseTest;
import com.selenium.pages.AddPIMPage;
import com.selenium.pages.PIMPage;
import com.selenium.utils.LoggerUtil;
import com.selenium.utils.WaitUtils;

public class AddPIMTest extends BaseTest {

	@Test
	public void verifyAddEmployee() {

		LoggerUtil.logger.info("Logging into OrangeHRM");

		loginToOrangeHRM();

		PIMPage pimPage = new PIMPage(getDriver());

		LoggerUtil.logger.info("Navigating to PIM Module");

		pimPage.clickPIM();

		WaitUtils.waitForSeconds(2);

		LoggerUtil.logger.info("Clicking Add Employee");

		pimPage.clickAddEmployee();

		WaitUtils.waitForSeconds(2);

		AddPIMPage addEmployee = new AddPIMPage(getDriver());

		LoggerUtil.logger.info("Entering First Name");

		addEmployee.enterFirstName("Paul");

		WaitUtils.waitForSeconds(1);

		LoggerUtil.logger.info("Entering Middle Name");

		addEmployee.enterMiddleName("A");

		WaitUtils.waitForSeconds(1);

		LoggerUtil.logger.info("Entering Last Name");

		addEmployee.enterLastName("Collings");

		WaitUtils.waitForSeconds(1);

		LoggerUtil.logger.info("Uploading Employee Photo");

		addEmployee.uploadPhoto("C:\\Users\\USER\\Downloads\\devanshphoto.png");

		WaitUtils.waitForSeconds(2);

		LoggerUtil.logger.info("Enabling Create Login Details");

		addEmployee.enableCreateLoginDetails();

		WaitUtils.waitForSeconds(2);

		LoggerUtil.logger.info("Entering Username");

		addEmployee.enterUsername("Paul123");

		WaitUtils.waitForSeconds(1);

		LoggerUtil.logger.info("Entering Password");

		addEmployee.enterPassword("Admin@123");

		WaitUtils.waitForSeconds(1);

		LoggerUtil.logger.info("Entering Confirm Password");

		addEmployee.enterConfirmPassword("Admin@123");

		WaitUtils.waitForSeconds(1);

		LoggerUtil.logger.info("Clicking Save Button");

		addEmployee.clickSave();

		LoggerUtil.logger.info("Employee Created Successfully");
	}
}