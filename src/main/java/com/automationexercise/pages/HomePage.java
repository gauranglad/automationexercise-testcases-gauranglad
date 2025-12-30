package com.automationexercise.pages;

import com.automationexercise.utility.Utility;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * Created by Jay Vaghani
 */
public class HomePage extends Utility {
    private static final Logger log = LogManager.getLogger(HomePage.class.getName());

    @CacheLookup
    @FindBy(xpath = "(//a[normalize-space()='Signup / Login'])[1]")
    WebElement loginLink;

    @CacheLookup
    @FindBy(xpath = "(//a[normalize-space()='Signup / Login'])[1]")
    WebElement registerLink;

    public void clickOnLoginLink() {
        clickOnElement(loginLink);
        log.info("Clicking on login link : " + loginLink.toString());
    }

    public void clickOnRegisterLink() {
        clickOnElement(registerLink);
        log.info("Clicking on register link : " + registerLink.toString());
    }

    @FindBy(xpath = "//a[normalize-space()='Test Cases']")
    WebElement testCaseLink;

    public void clickOnTestCase() {
        clickOnElement(testCaseLink);
    }

    @FindBy(xpath = "//a[@href='/products']")
    WebElement products;

    public void clickOnProduct() {
        clickOnElement(products);
    }


}