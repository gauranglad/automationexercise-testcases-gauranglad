package com.automationexercise.pages;

import com.automationexercise.utility.Utility;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SubscriptionPage extends Utility {

    @FindBy(tagName = "footer")
    WebElement footer;

    public void footerScroll() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    @FindBy(id = "susbscribe_email")
    WebElement subscribeEmail;

    public void enterSubscriptionEMail(String email) {
        sendTextToElement(subscribeEmail, email);
    }

    @FindBy(id = "subscribe")
    WebElement subscribe;

    public void clickOnSubscribe() {
        clickOnElement(subscribe);
    }

    @FindBy(xpath = "//h2[normalize-space()='Subscription']")
    WebElement subscriptionHeading;

    public String getSubscriptionHeading(){
        return getTextFromElement(subscriptionHeading);
    }

    @FindBy(xpath = "//a[normalize-space()='Cart']")
    WebElement cart;

    public void clickOnCart(){
        clickOnElement(cart);
    }
}
