package com.pandemic.cucumber.hooks;

//import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.Scenario;

import com.pandemic.cucumber.Config.Base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
//import com.aventstack.extentreports.gherkin.model.Scenario;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;


public class Hooks extends Base {

    // Shared ExtentReport objects
    public static ExtentSparkReporter spark;
    public static ExtentReports extReports;
    public static ExtentTest test;

    @BeforeAll // runs once before all scenario
    public static void beforeAll() {
        // Setup Extent Report output file
        spark = new ExtentSparkReporter("./reports/ExtentReport.html");
        extReports = new ExtentReports();
        extReports.attachReporter(spark);
    }

    @AfterAll
    public static void afterAll() {
        // Write all results to the report after tests run
        extReports.flush();
    }

    @Before // runs once before each scenario
    public void beforeScenario(Scenario scenario) {
        // Create a test in report (can be dynamic if scenario object passed)
        test = extReports.createTest(scenario.getName()); // adjust name if needed
        launchBrowser();
    }

    @After
    public void afterScenario() {
        // Optional delay for debugging
        sleep(4000);
        driver.quit();
    }
//    tagged hooks @Before("@Smoke")
//    other hooks are BeforeStep , AfterStep which runs before and after each step
}
