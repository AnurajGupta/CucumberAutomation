package com.pandemic.cucumber.Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests; // Base class from Cucumber that 
//integrates with TestNG. By extending this, each scenario is run as a TestNG test.

import io.cucumber.testng.CucumberOptions; // Lets you configure how and where Cucumber will run your tests.

@CucumberOptions(
    features = "src/test/java/com/pandemic/cucumber/Features",
    glue = {"com.pandemic.cucumber.StepDefination","com.pandemic.cucumber.hooks"},
    plugin = {"pretty", "html:target/cucumber-reports.html"},
    monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
}

// This TestRunner class is what tells Cucumber where to find your tests and how to run them with TestNG.


// ------------------------------------------------------------------------------------



//import io.cucumber.junit.CucumberOptions;
//import io.cucumber.testng.AbstractTestNGCucumberTests;


//@CucumberOptions(
//		monochrome= true,
//		glue = {"com.pandemic.cucumber.StepDefination","com.pandemic.cucumber.hooks"},
//		features = "src/test/java/com/pandemic/cucumber/Features",
//		plugin = {"pretty", "html:target/cucumber-reports.html"}
//		
//		)
//
//public class TestRunner extends AbstractTestNGCucumberTests{
//	
//}