package com.zeenath.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    private final By placeOrderButton = By.cssSelector("a[href='/payment']");
    private final By nameOnCard = By.cssSelector("input[data-qa='name-on-card']");
    private final By cardNumber = By.cssSelector("input[data-qa='card-number']");
    private final By cvc = By.cssSelector("input[data-qa='cvc']");
    private final By expiryMonth = By.cssSelector("input[data-qa='expiry-month']");
    private final By expiryYear = By.cssSelector("input[data-qa='expiry-year']");
    private final By payButton = By.cssSelector("button[data-qa='pay-button']");
    private final By confirmationMessage = By.xpath("//p[contains(., 'Congratulations')]");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void placeOrder() {
        click(placeOrderButton);
    }

    public void payWithCard(String name, String number, String cvcCode, String month, String year) {
        type(nameOnCard, name);
        type(cardNumber, number);
        type(cvc, cvcCode);
        type(expiryMonth, month);
        type(expiryYear, year);
        click(payButton);
    }

    public String getConfirmationMessage() {
        return textOf(confirmationMessage);
    }
}