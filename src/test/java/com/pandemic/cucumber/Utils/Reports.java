package com.pandemic.cucumber.Utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

public class Reports {

    // Generates a step-level report with optional screenshot on failure
    public static void generateReport(WebDriver driver, ExtentTest test, Status status, String stepMessage) {
        if (status.equals(Status.PASS)) {
            test.log(status, stepMessage);
        } else if (status.equals(Status.FAIL)) {
            // Take screenshot if status is FAIL
            String screenShotPath = captureScreenshot(driver, stepMessage);
            try {
                test.log(status, stepMessage,
                        MediaEntityBuilder.createScreenCaptureFromPath(screenShotPath).build());
            } catch (WebDriverException e) {
                e.printStackTrace();
                test.log(status, stepMessage + " (Screenshot failed to add)");
            }
        } else {
            test.log(status, stepMessage); // For INFO, WARNING, SKIP, etc.
        }
    }

    // Takes and stores a screenshot, returns file path
    public static String captureScreenshot(WebDriver driver, String fileLabel) {
        String userDir = System.getProperty("user.dir");
        Date date = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy_HH_mm_ss");
        String dateTime = sdf.format(date);

        String fileName = fileLabel.replaceAll("[^a-zA-Z0-9]", "_"); // Safe/unique filename
        String screenshotPath = userDir + "/screenshots/" + fileName + "_" + dateTime + ".png";

        TakesScreenshot scrShot = (TakesScreenshot) driver;
        File srcFile = scrShot.getScreenshotAs(OutputType.FILE);
        File destFile = new File(screenshotPath);

        try {
            FileUtils.copyFile(srcFile, destFile);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return screenshotPath;
    }
}
