package com.zeenath.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {

    private final By cartRows = By.cssSelector("#cart_info_table tbody tr");
    private final By emptyCartMessage = By.id("empty_cart");
    private final By proceedToCheckoutButton = By.cssSelector("a.check_out");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public CartPage open() {
        driver.get(BASE_URL + "/view_cart");
        return this;
    }

    public int getItemCount() {
        waitVisible(cartRows);
        return driver.findElements(cartRows).size();
    }

    public String getQuantity(int productId) {
        return textOf(By.cssSelector("#product-" + productId + " .cart_quantity button"));
    }

    public void removeProduct(int productId) {
        click(By.cssSelector("#product-" + productId + " .cart_quantity_delete"));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("product-" + productId)));
    }

    public boolean isEmptyMessageShown() {
        return isVisible(emptyCartMessage);
    }

    public void proceedToCheckout() {
        click(proceedToCheckoutButton);
    }
}