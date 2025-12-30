package com.automationexercise.steps;

import com.automationexercise.pages.HomePage;
import com.automationexercise.pages.LoginPage;
import com.automationexercise.pages.RegisterPage;
import com.automationexercise.utility.Utility;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.commons.math3.stat.inference.TestUtils;
import org.testng.Assert;

import java.util.List;

public class RegisterSteps {
    @When("I click on register link")
    public void iClickOnRegisterLink() {
        new HomePage().clickOnRegisterLink();

    }

    @And("I verify {string} is visible")
    public void iVerifyIsVisible(String userText) {
        Assert.assertEquals(userText, new RegisterPage().newUserText(), "Required text not visisble");
    }

    @And("I enter Name {string} email {string} and click on signup button")
    public void iEnterNameEmailAndClickOnSignupButton(String name, String email) {
        new RegisterPage().enterName(Utility.getRandomString(6));
        new RegisterPage().enterEmail(Utility.getRandomString(5) + "Test@test.com");
        new RegisterPage().clickOnSignUp();
    }

    @And("I verify {string} is visible on registration page")
    public void iVerifyIsVisibleOnRegistrationPage(String register) {
        Assert.assertEquals(register, new RegisterPage().getRegisterText(), "Register heading not display");
    }

    @And("I enter user details firstName lastname company name address country state city zipcode and mobile number")
    public void iEnterUserDetailsFirstNameLastnameCompanyNameAddressCountryStateCityZipcodeAndMobileNumber() {
        new RegisterPage().selectGender();
        new RegisterPage().inputPassword("Lnarendra@143");
        new RegisterPage().daySelect("29");
        new RegisterPage().monthSelect("12");
        new RegisterPage().yearSelect("1992");
        new RegisterPage().clickNewsLetter();
        new RegisterPage().clickReceive();
        new RegisterPage().enterAddressFirstName(Utility.getRandomString(6));
        new RegisterPage().enterAddressLastName(Utility.getRandomString(6));
        new RegisterPage().enterAddressCompany(Utility.getRandomString(5) + "Ltd");
        new RegisterPage().address1(Utility.getRandomString(10));
        new RegisterPage().address2(Utility.getRandomString(11));
        new RegisterPage().selectCountry("India");
        new RegisterPage().insertState("Gujarat");
        new RegisterPage().insertCity("Navsari");
        new RegisterPage().insertZipcode("396530");
        new RegisterPage().insertMobileNumber("+919624036824");
        new RegisterPage().clickOnCreateAccount();
        Assert.assertEquals(new RegisterPage().getSuccessfullyText(), "ACCOUNT CREATED!", "Account create heading not display");
        new RegisterPage().clickOnContinue();
        new RegisterPage().clickOnAccountDelete();
        Assert.assertEquals(new RegisterPage().getDeleteAccountText(), "ACCOUNT DELETED!", "Delete account heading  not display");
        new RegisterPage().clickOnContinue();
    }

    @And("I enter Name {string} already register email {string} and click on signup button")
    public void iEnterNameAlreadyRegisterEmailAndClickOnSignupButton(String arg0, String arg1) {
        new RegisterPage().enterName(Utility.getRandomString(6));
        new RegisterPage().enterEmail("xB4fPTest@test.com");
        new RegisterPage().clickOnSignUp();
    }

    @Then("I verify error message {string} is display")
    public void iVerifyErrorMessageIsDisplay(String errorMessage) {
        Assert.assertEquals(new RegisterPage().getErrorMessage(),errorMessage,"Error message not display");
    }


}
