package com.zeenath.qa.tests.ui;

import com.zeenath.qa.api.ApiClient;
import com.zeenath.qa.api.TestUser;
import com.zeenath.qa.base.BaseTest;
import com.zeenath.qa.pages.CartPage;
import com.zeenath.qa.pages.CheckoutPage;
import com.zeenath.qa.pages.LoginPage;
import com.zeenath.qa.pages.ProductDetailsPage;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class CheckoutTests extends BaseTest {

    private TestUser user;

    @BeforeClass
    public void createTestUser() {
        user = ApiClient.createFreshUser();
    }

    @AfterClass(alwaysRun = true)
    public void deleteTestUser() {
        if (user != null) {
            ApiClient.deleteAccount(user);
        }
    }

    @Test(description = "A logged-in user can place an order end to end")
    public void loggedInUserCanPlaceOrder() {
        LoginPage loginPage = new LoginPage(driver).open();
        loginPage.login(user.email(), user.password());
        loginPage.getLoggedInText();

        ProductDetailsPage details = new ProductDetailsPage(driver).open(1);
        details.addToCart();
        details.viewCart();

        new CartPage(driver).proceedToCheckout();

        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.placeOrder();
        checkout.payWithCard("Zeenath QA", "4111111111111111", "123", "12", "2030");

        Assert.assertEquals(checkout.getConfirmationMessage(), "Congratulations! Your order has been confirmed!");
    }
}