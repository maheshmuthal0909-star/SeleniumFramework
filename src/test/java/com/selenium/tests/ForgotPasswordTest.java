package com.selenium.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.selenium.base.BaseTest;
import com.selenium.pages.ForgotPasswordPage;

public class ForgotPasswordTest
        extends BaseTest {

    @Test
    public void verifyForgotPassword() {

        BaseTest.getDriver().get(
            "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        ForgotPasswordPage page =
                new ForgotPasswordPage(
                        BaseTest.getDriver());

        page.clickForgotPassword();

        page.enterUsername("Admin");

        page.clickResetPassword();

        Assert.assertTrue(
                BaseTest.getDriver()
                        .getPageSource()
                        .contains(
                         "Reset Password link sent successfully"));
    }
}