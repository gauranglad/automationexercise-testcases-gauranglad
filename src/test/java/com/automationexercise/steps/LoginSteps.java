package com.automationexercise.steps;

import com.automationexercise.pages.HomePage;
import com.automationexercise.pages.LoginPage;
import com.automationexercise.utility.Utility;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.extern.java.Log;
import org.testng.Assert;

public class LoginSteps {
    @Given("I am on homepage")
    public void iAmOnHomepage() {

    }

    @When("I click on login link")
    public void iClickOnLoginLink() {
        new HomePage().clickOnLoginLink();
    }

    @And("I verify loginPage {string} is visible")
    public void iVerifyLoginPageIsVisible(String loginHeading) {
        Assert.assertEquals(new LoginPage().getLoginPageHeading(), loginHeading, "Login heading not display as per requirement");

    }

    @And("I enter email address and password and click on login button")
    public void iEnterEmailAddressAndPasswordAndClickOnLoginButton() {
        new LoginPage().insertEmail("xB4fPTest@test.com");
        new LoginPage().insertPassword("Lnarendra@143");
        new LoginPage().clickOnLoginButton();
    }

    @And("I enter invalid email address and password and click on login button")
    public void iEnterInvalidEmailAddressAndPasswordAndClickOnLoginButton() {
        new LoginPage().insertEmail(Utility.getRandomString(5) + "test@test.com");
        new LoginPage().insertPassword(Utility.getRandomString(8));
        new LoginPage().clickOnLoginButton();
    }

    @Then("I verify error message {string} is visible")
    public void iVerifyErrorMessageIsVisible(String errorMessage) {
        Assert.assertEquals(new LoginPage().getErrorMessage(), errorMessage, "Error message not display");
    }

    @And("I click on logout link")
    public void iClickOnLogoutLink() {
        new LoginPage().clickOnLogoutLink();
    }

    @Then("I successfully logout and navigate to login page")
    public void iSuccessfullyLogoutAndNavigateToLoginPage() {
        Assert.assertEquals(new LoginPage().getLoginPageHeading(), "Login to your account", "Login heading not display as per requirement");

    }
}
