package com.automationexercise.pages;

import com.automationexercise.utility.Utility;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;


public class LoginPage extends Utility {

    @FindBy(name = "email")
    WebElement emailAddress;

    public void insertEmail(String email) {
        sendTextToElement(emailAddress, email);
    }

    @FindBy(name = "password")
    WebElement passwordField;

    public void insertPassword(String password) {
        sendTextToElement(passwordField, password);
    }

    @FindBy(xpath = "//button[normalize-space()='Login']")
    WebElement loginButton;

    public void clickOnLoginButton() {
        clickOnElement(loginButton);
    }

    @FindBy(xpath = "//h2[normalize-space()='Login to your account']")
    WebElement loginPageHeading;

    public String getLoginPageHeading() {
        return getTextFromElement(loginPageHeading);
    }

    @FindBy(xpath = "//p[normalize-space()='Your email or password is incorrect!']")
    WebElement errorMessage;

    public String getErrorMessage() {
        return getTextFromElement(errorMessage);
    }

    @FindBy(xpath = "//a[normalize-space()='Logout']")
    WebElement logoutLink;

    public void clickOnLogoutLink() {
        clickOnElement(logoutLink);
    }
}
