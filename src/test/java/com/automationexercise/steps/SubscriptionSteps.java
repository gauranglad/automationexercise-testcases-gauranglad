package com.automationexercise.steps;

import com.automationexercise.pages.SubscriptionPage;
import com.automationexercise.utility.Utility;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class SubscriptionSteps {
    @When("I scroll down to footer")
    public void iScrollDownToFooter() {
        new SubscriptionPage().footerScroll();
    }

    @And("I verify subscription heading {string}")
    public void iVerifySubscriptionHeading(String heading) {
        Assert.assertEquals(new SubscriptionPage().getSubscriptionHeading(), heading, "Subscription not display");
    }

    @And("I enter email address to subscription field and click")
    public void iEnterEmailAddressToSubscriptionFieldAndClick() {
        new SubscriptionPage().enterSubscriptionEMail(Utility.getRandomString(4) + "test@user.com");
        new SubscriptionPage().clickOnSubscribe();
    }

    @Then("I verify {string} message")
    public void iVerifyMessage(String arg0) {

    }

    @When("I click on cart")
    public void iClickOnCart() {
        new SubscriptionPage().clickOnCart();
    }
}
