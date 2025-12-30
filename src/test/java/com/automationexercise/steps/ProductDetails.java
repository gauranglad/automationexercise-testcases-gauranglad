package com.automationexercise.steps;

import com.automationexercise.browserfactory.ManageBrowser;
import com.automationexercise.pages.HomePage;
import com.automationexercise.pages.ProductPage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class ProductDetails {
    @When("I click on products link button")
    public void iClickOnProductsLinkButton() {
        new HomePage().clickOnProduct();
    }

    @And("I navigate to all products page")
    public void iNavigateToAllProductsPage() {
        Assert.assertEquals(ManageBrowser.driver.getCurrentUrl(), "https://automationexercise.com/products", "This is not a product page");
    }

    @And("I click on view product on first product")
    public void iClickOnViewProductOnFirstProduct() {
        new ProductPage().clickOnFirstProduct();
    }

    @And("I navigate to product detail page")
    public void iNavigateToProductDetailPage() {

    }

    @Then("I verify product details are display")
    public void iVerifyProductDetailsAreDisplay() {
        Assert.assertTrue(new ProductPage().isProductNameVisible());
        Assert.assertTrue(new ProductPage().isCategoryVisible());
        Assert.assertTrue(new ProductPage().isPriceVisible());
        Assert.assertTrue(new ProductPage().isAvailabilityVisible());
        Assert.assertTrue(new ProductPage().isConditionVisible());
        Assert.assertTrue(new ProductPage().isBrandVisible());
    }

    @And("I search product {string}")
    public void iSearchProduct(String product) {
        new ProductPage().searchProduct(product);
        new ProductPage().clickOnSearchButton();
    }

    @Then("I verify search product {string} is display")
    public void iVerifySearchProductIsDisplay(String product) {
        Assert.assertTrue(new ProductPage().verifyProductSearch(product));
    }
}
