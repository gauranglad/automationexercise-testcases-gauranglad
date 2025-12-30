package com.automationexercise.steps;

import com.automationexercise.browserfactory.ManageBrowser;
import com.automationexercise.pages.HomePage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class TestCasePage {
    @When("I click on test cases button")
    public void iClickOnTestCasesButton() {
        new HomePage().clickOnTestCase();
    }

    @Then("I navigae to test cases page")
    public void iNavigaeToTestCasesPage() {
        Assert.assertEquals(ManageBrowser.driver.getCurrentUrl(),"https://automationexercise.com/test_cases","Page not navigate as per requirement");
    }
}
