package com.zeenath.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage extends BasePage {

    private final By productName = By.cssSelector(".product-information h2");
    private final By productPrice = By.cssSelector(".product-information span span");
    private final By productCategory = By.xpath("//div[@class='product-information']/p[contains(., 'Category')]");
    private final By quantityBox = By.id("quantity");
    private final By addToCartButton = By.cssSelector("button.cart");
    private final By viewCartLink = By.cssSelector("#cartModal a[href='/view_cart']");

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    public ProductDetailsPage open(int productId) {
        driver.get(BASE_URL + "/product_details/" + productId);
        waitVisible(productName);
        return this;
    }

    public String getName() {
        return textOf(productName);
    }

    public String getPrice() {
        return textOf(productPrice);
    }

    public String getCategory() {
        return textOf(productCategory);
    }

    public void setQuantity(int quantity) {
        type(quantityBox, String.valueOf(quantity));
    }

    public void addToCart() {
        click(addToCartButton);
        waitVisible(viewCartLink);
    }

    public void viewCart() {
        click(viewCartLink);
    }
}