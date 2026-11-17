package com.zeenath.qa.tests.ui;

import com.zeenath.qa.base.BaseTest;
import com.zeenath.qa.pages.ProductDetailsPage;
import com.zeenath.qa.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.List;

public class ProductTests extends BaseTest {

    @DataProvider(name = "searchTerms")
    public Object[][] searchTerms() {
        return new Object[][] {{"Top"}, {"Dress"}, {"Jeans"}};
    }

    @Test(dataProvider = "searchTerms", description = "Search shows matching products")
    public void searchShowsMatchingProducts(String term) {
        ProductsPage productsPage = new ProductsPage(driver).open();
        productsPage.search(term);

        Assert.assertEquals(productsPage.getResultsTitle().toUpperCase(), "SEARCHED PRODUCTS");
        List<String> names = productsPage.getProductNames();
        Assert.assertFalse(names.isEmpty(), "No products found for: " + term);
        Assert.assertTrue(names.stream().anyMatch(name -> name.toLowerCase().contains(term.toLowerCase())),
                "No product name contains '" + term + "': " + names);
    }

    @Test(description = "Product details page shows name, price and category")
    public void productDetailsAreShown() {
        ProductDetailsPage details = new ProductDetailsPage(driver).open(1);

        Assert.assertEquals(details.getName(), "Blue Top");
        Assert.assertTrue(details.getPrice().startsWith("Rs."), "Unexpected price: " + details.getPrice());
        Assert.assertTrue(details.getCategory().contains("Women > Tops"),
                "Unexpected category: " + details.getCategory());
    }
}