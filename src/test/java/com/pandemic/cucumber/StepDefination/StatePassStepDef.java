package com.pandemic.cucumber.StepDefination;

import com.pandamic.cucumber.Pages.StatePassPage;
import com.pandemic.cucumber.Utils.ExcelUtil;
import com.pandemic.cucumber.hooks.Hooks;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.en.*;



public class StatePassStepDef {

    WebDriver driver = Hooks.driver;
    ExtentTest test = Hooks.test;
    StatePassPage statePassPage;
    String baseUrl="https://webapps.tekstac.com/SeleniumApp2/Pandemic/StatePass.html";

    @Given("the user is on the State Pass page")
    public void user_is_on_state_pass_page() {
        driver.get(baseUrl);
        statePassPage = new StatePassPage(driver, test);
        
    }

    @When("the user enters {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string},{string}")
    public void the_user_enters_all_details(String name, String state, String gender, String email,
                                            String m1, String m2, String m3, String aadhaar,
                                            String reason, String travelBy, String remarks,String date) {
        statePassPage.enterName(name);
        statePassPage.selectState(state);
        statePassPage.selectGender(gender);
        statePassPage.enterEmail(email);
        statePassPage.enterMobile(m1, m2, m3);
        statePassPage.enterAadhaar(aadhaar);
        statePassPage.selectReason(reason);
        statePassPage.selectTravelBy(travelBy);
        statePassPage.enterRemarks(remarks);
        statePassPage.enterDate(date);
    }

    @When("the user clicks the Submit button")
    public void the_user_clicks_submit_button() {
        statePassPage.clickSubmit();
    }

    @Then("the user should see the submitted details in the confirmation view")
    public void user_should_see_confirmation() {
        boolean result = statePassPage.isConfirmationVisible();
        Assert.assertTrue("Confirmation was not shown", result); // prints message when false,ignores if true
    }

    @When("the user clicks the Submit button without filling the form")
    public void user_submits_without_input() {
        statePassPage.clickSubmit();
    }

    @Then("the user should see a validation message")
    public void user_should_see_validation_message() {
        boolean result = statePassPage.isValidationMessageVisible();
        Assert.assertTrue("Validation message not displayed", result);
    }
    
    @Then("the user should see a mobile number validation error")
    public void the_user_should_see_mobile_validation_error() {
        boolean result = statePassPage.isMobileValidationErrorVisible();
        Assert.assertTrue("Mobile number validation error not displayed", result);
    }

    
    
    @When("the user enters {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}")
    public void the_user_enters_personal_details(String name, String state, String gender,
                                                 String m1, String m2, String m3,
                                                 String aadhaar, String reason, String travelBy,
                                                 String AnythingToSay, String date) {
        statePassPage.enterName(name);
        statePassPage.selectState(state);
        statePassPage.selectGender(gender);
        statePassPage.enterMobile(m1, m2, m3);
        statePassPage.enterAadhaar(aadhaar);
        statePassPage.selectReason(reason);
        statePassPage.selectTravelBy(travelBy);
        statePassPage.enterRemarks(AnythingToSay);
        statePassPage.enterDate(date);
    }
    @And("the user enters Invalid Email from Excel File")
    public void the_user_enters_invalid_email_from_excel_file() {
    	String invalidEmail = ExcelUtil.readEmailFromExcel("InvalidEmail.xlsx", "Sheet1", 1); 
        statePassPage.enterEmail(invalidEmail);
    }
    @Then("the user should see an email validation error")
    public void Invalid_Email() {
    	boolean result=statePassPage.invalidEmail();
    	Assert.assertTrue("Validation message not displayed", result); // displays message if assertion fails
    	
    }



}
