package com.automationexercise.pages;

import com.automationexercise.utility.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WrapsElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends Utility {

    @FindBy(xpath = "//h2[normalize-space()='New User Signup!']")
    WebElement newUserSignUp;

    public String newUserText() {
        return getTextFromElement(newUserSignUp);
    }

    @FindBy(xpath = "//input[@placeholder='Name']")
    WebElement nameField;

    public void enterName(String name) {
        sendTextToElement(nameField, name);
    }

    @FindBy(xpath = "//input[@data-qa='signup-email']")
    WebElement emailField;

    public void enterEmail(String email) {
        sendTextToElement(emailField, email);
    }

    @FindBy(xpath = "//button[normalize-space()='Signup']")
    WebElement signUpButton;

    public void clickOnSignUp() {
        clickOnElement(signUpButton);
    }

    @FindBy(xpath = "//b[normalize-space()='Enter Account Information']")
    WebElement registerHeading;

    public String getRegisterText() {
        return getTextFromElement(registerHeading);
    }

    @FindBy(id = "id_gender1")
    WebElement title;

    public void selectGender() {
        clickOnElement(title);
    }

    @FindBy(id = "password")
    WebElement sendPassword;

    public void inputPassword(String password) {
        sendTextToElement(sendPassword, password);
    }

    @FindBy(id = "days")
    WebElement selectDays;

    public void daySelect(String day) {
        selectByValueFromDropDown(selectDays, day);
    }

    @FindBy(id = "months")
    WebElement selectMonth;

    public void monthSelect(String month) {
        selectByValueFromDropDown(selectMonth, month);
    }

    @FindBy(id = "years")
    WebElement selectYear;

    public void yearSelect(String year) {
        selectByValueFromDropDown(selectYear, year);
    }

    @FindBy(id = "newsletter")
    WebElement newsLetter;

    public void clickNewsLetter() {
        clickOnElement(newsLetter);
    }

    @FindBy(id = "optin")
    WebElement receiveOffer;

    public void clickReceive() {
        clickOnElement(receiveOffer);
    }

    @FindBy(id = "first_name")
    WebElement addressFirstName;

    public void enterAddressFirstName(String name) {
        sendTextToElement(addressFirstName, name);
    }

    @FindBy(id = "last_name")
    WebElement addressLastName;

    public void enterAddressLastName(String lName) {
        sendTextToElement(addressLastName, lName);
    }

    @FindBy(id = "company")
    WebElement addressCompany;

    public void enterAddressCompany(String cName) {
        sendTextToElement(addressCompany, cName);
    }

    @FindBy(id = "address1")
    WebElement address1;

    public void address1(String address) {
        sendTextToElement(address1, address);
    }

    @FindBy(id = "address2")
    WebElement address2;

    public void address2(String address) {
        sendTextToElement(address2, address);
    }

    @FindBy(id = "country")
    WebElement countrySelect;

    public void selectCountry(String country) {
        selectByValueFromDropDown(countrySelect, country);
    }

    @FindBy(id = "state")
    WebElement getState;

    public void insertState(String stateName) {
        sendTextToElement(getState, stateName);
    }

    @FindBy(id = "city")
    WebElement sendCity;

    public void insertCity(String cityName) {
        sendTextToElement(sendCity, cityName);
    }

    @FindBy(id = "zipcode")
    WebElement zipcode;

    public void insertZipcode(String zipCode) {
        sendTextToElement(zipcode, zipCode);
    }

    @FindBy(id = "mobile_number")
    WebElement mobile_number;

    public void insertMobileNumber(String mobileNumber) {
        sendTextToElement(mobile_number, mobileNumber);
    }

    @FindBy(xpath = "//button[normalize-space()='Create Account']")
    WebElement createAccount;

    public void clickOnCreateAccount() {
        clickOnElement(createAccount);
    }

    @FindBy(xpath = "//b[normalize-space()='Account Created!']")
    WebElement accountCreated;

    public String getSuccessfullyText() {
        return getTextFromElement(accountCreated);
    }

    @FindBy(xpath = "//a[@class='btn btn-primary']")
    WebElement continueButton;

    public void clickOnContinue() {
        clickOnElement(continueButton);
    }

    @FindBy(xpath = "//a[normalize-space()='Delete Account']")
    WebElement deleteAccount;

    public void clickOnAccountDelete() {
        clickOnElement(deleteAccount);
    }

    @FindBy(xpath = "//b[normalize-space()='Account Deleted!']")
    WebElement accountDeleted;

    public String getDeleteAccountText() {
        return getTextFromElement(accountDeleted);
    }

    @FindBy(xpath = "//p[normalize-space()='Email Address already exist!']")
    WebElement errorMessage;

    public String getErrorMessage() {
        return getTextFromElement(errorMessage);
    }

}

