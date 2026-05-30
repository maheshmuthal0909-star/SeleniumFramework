package com.selenium.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.selenium.base.BaseTest;
import com.selenium.reports.ExtentManager;
import com.selenium.utils.ScreenshotUtil;

public class TestListener implements ITestListener {

    ExtentReports extent = ExtentManager.getInstance();
    ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {

        test = extent.createTest(
                result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test.pass("Test Passed");

        // Screenshot only for Selenium tests
        if (!(result.getInstance() instanceof BaseTest)) {
            return;
        }

        try {

            if (BaseTest.getDriver() != null) {

                String path = ScreenshotUtil.captureScreenshot(
                        BaseTest.getDriver(),
                        result.getMethod().getMethodName());

                if (path != null) {
                    test.addScreenCaptureFromPath("../" + path);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.fail(result.getThrowable());

        // Screenshot only for Selenium tests
        if (!(result.getInstance() instanceof BaseTest)) {
            return;
        }

        try {

            if (BaseTest.getDriver() != null) {

                String path = ScreenshotUtil.captureScreenshot(
                        BaseTest.getDriver(),
                        result.getMethod().getMethodName());

                if (path != null) {
                    test.addScreenCaptureFromPath("../" + path);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        test.skip("Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {

        extent.flush();
    }
}