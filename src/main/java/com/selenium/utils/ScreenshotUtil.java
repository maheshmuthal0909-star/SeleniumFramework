package com.selenium.utils;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtil {

    public static String captureScreenshot(
            WebDriver driver,
            String testName) {

        try {

            File screenshotDir = new File("screenshots");

            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }

            String path = "screenshots/" + testName + ".png";

            File src = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            FileUtils.copyFile(src, new File(path));

            return path;

        } catch (IOException e) {

            e.printStackTrace();
            return null;

        } catch (Exception e) {

            System.out.println(
                    "Unable to capture screenshot : "
                            + e.getMessage());

            return null;
        }
    }
}