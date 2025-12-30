package com.automationexercise.pages;

import com.automationexercise.utility.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class ProductPage extends Utility {

    @FindBy(xpath = "//h2[@class='title text-center']")
    WebElement productHeading;

    public String getProductHeadingText() {
        return getTextFromElement(productHeading);
    }

    @FindBy(xpath = "//div[@class='col-sm-9 padding-right']//div[2]//div[1]//div[2]//ul[1]//li[1]//a[1]")
    WebElement firstProduct;

    public void clickOnFirstProduct() {
        clickOnElementScroll(firstProduct);
    }

    @FindBy(id = "search_product")
    WebElement searchInput;

    public void searchProduct(String product) {
        sendTextToElement(searchInput, product);
    }

    @FindBy(id = "submit_search")
    WebElement searchButton;

    public void clickOnSearchButton() {
        clickOnElement(searchButton);
    }

    @FindBy(xpath = "//div[@class='productinfo text-center']/p")
    List<WebElement> searchedProductNames;

    public boolean verifyProductSearch(String expectedText) {
        for (WebElement product : searchedProductNames) {
            String actualName = product.getText().toLowerCase();
            if (!actualName.contains(expectedText.toLowerCase())) {
                return false;
            }
        }
        return true;
    }

    @FindBy(xpath = "//div[@class='product-information']/h2")
    WebElement productName;

    @FindBy(xpath = "//div[@class='product-information']/p[1]")
    WebElement category;

    @FindBy(xpath = "//div[@class='product-information']/span/span")
    WebElement price;

    @FindBy(xpath = "//div[@class='product-information']//b[contains(text(),'Availability')]")
    WebElement availability;

    @FindBy(xpath = "//div[@class='product-information']//b[contains(text(),'Condition')]")
    WebElement condition;

    @FindBy(xpath = "//div[@class='product-information']//b[contains(text(),'Brand')]")
    WebElement brand;

    public boolean isProductNameVisible() {
        return productName.isDisplayed();
    }

    public boolean isCategoryVisible() {
        return category.isDisplayed();
    }

    public boolean isPriceVisible() {
        return price.isDisplayed();
    }

    public boolean isAvailabilityVisible() {
        return availability.isDisplayed();
    }

    public boolean isConditionVisible() {
        return condition.isDisplayed();
    }

    public boolean isBrandVisible() {
        return brand.isDisplayed();
    }
}
