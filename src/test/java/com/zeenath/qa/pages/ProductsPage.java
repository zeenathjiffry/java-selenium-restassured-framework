package com.zeenath.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class ProductsPage extends BasePage {

    private final By searchBox = By.id("search_product");
    private final By searchButton = By.id("submit_search");
    private final By resultsTitle = By.cssSelector(".features_items h2.title");
    private final By productNames = By.cssSelector(".features_items .productinfo p");
    private final By continueShoppingButton = By.cssSelector("#cartModal button.close-modal");
    private final By cartModal = By.id("cartModal");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public ProductsPage open() {
        driver.get(BASE_URL + "/products");
        waitVisible(searchBox);
        return this;
    }

    public void search(String term) {
        type(searchBox, term);
        click(searchButton);
    }

    public String getResultsTitle() {
        return textOf(resultsTitle);
    }

    public List<String> getProductNames() {
        waitVisible(productNames);
        return driver.findElements(productNames).stream()
                .map(element -> element.getText().trim())
                .toList();
    }

    public void addToCart(int productId) {
        click(By.cssSelector(".productinfo a.add-to-cart[data-product-id='" + productId + "']"));
        waitVisible(continueShoppingButton);
    }

    public void continueShopping() {
        click(continueShoppingButton);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(cartModal));
    }
}