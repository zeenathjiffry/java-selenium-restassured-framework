package com.zeenath.qa.tests.ui;

import com.zeenath.qa.base.BaseTest;
import com.zeenath.qa.pages.CartPage;
import com.zeenath.qa.pages.ProductDetailsPage;
import com.zeenath.qa.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTests extends BaseTest {

    @Test(description = "Two different products can be added to the cart")
    public void addTwoProductsToCart() {
        ProductsPage productsPage = new ProductsPage(driver).open();
        productsPage.addToCart(1);
        productsPage.continueShopping();
        productsPage.addToCart(2);
        productsPage.continueShopping();

        CartPage cartPage = new CartPage(driver).open();
        Assert.assertEquals(cartPage.getItemCount(), 2);
    }

    @Test(description = "A chosen quantity is kept in the cart")
    public void productQuantityIsKeptInCart() {
        ProductDetailsPage details = new ProductDetailsPage(driver).open(1);
        details.setQuantity(4);
        details.addToCart();
        details.viewCart();

        CartPage cartPage = new CartPage(driver);
        Assert.assertEquals(cartPage.getQuantity(1), "4");
    }

    @Test(description = "Removing the only product leaves the cart empty")
    public void removeProductFromCart() {
        ProductDetailsPage details = new ProductDetailsPage(driver).open(1);
        details.addToCart();
        details.viewCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.removeProduct(1);

        Assert.assertTrue(cartPage.isEmptyMessageShown(), "Empty-cart message not shown");
    }
}