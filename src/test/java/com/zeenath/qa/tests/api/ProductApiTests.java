package com.zeenath.qa.tests.api;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

import static com.zeenath.qa.api.ApiClient.json;
import static com.zeenath.qa.api.ApiClient.request;

public class ProductApiTests {

    @Test(description = "GET /productsList returns all products with their details")
    public void getAllProductsReturnsProductList() {
        Response response = request().get("/productsList");

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertTrue(response.time() < 10000, "Response too slow: " + response.time() + " ms");

        JsonPath body = json(response);
        Assert.assertEquals(body.getInt("responseCode"), 200);

        List<Map<String, Object>> products = body.getList("products");
        Assert.assertFalse(products.isEmpty(), "Product list is empty");
        for (String field : List.of("id", "name", "price", "brand", "category")) {
            Assert.assertTrue(products.get(0).containsKey(field), "Product is missing field: " + field);
        }
    }

    @Test(description = "POST /productsList is not supported")
    public void postToProductsListIsNotSupported() {
        JsonPath body = json(request().post("/productsList"));

        Assert.assertEquals(body.getInt("responseCode"), 405);
        Assert.assertEquals(body.getString("message"), "This request method is not supported.");
    }

    @Test(description = "GET /brandsList returns all brands")
    public void getAllBrandsReturnsBrandList() {
        Response response = request().get("/brandsList");

        Assert.assertEquals(response.statusCode(), 200);
        JsonPath body = json(response);
        Assert.assertEquals(body.getInt("responseCode"), 200);
        Assert.assertFalse(body.getList("brands").isEmpty(), "Brand list is empty");
    }

    @Test(description = "PUT /brandsList is not supported")
    public void putToBrandsListIsNotSupported() {
        JsonPath body = json(request().put("/brandsList"));

        Assert.assertEquals(body.getInt("responseCode"), 405);
        Assert.assertEquals(body.getString("message"), "This request method is not supported.");
    }

    @Test(description = "POST /searchProduct returns matching products")
    public void searchProductReturnsResults() {
        JsonPath body = json(request().formParam("search_product", "top").post("/searchProduct"));

        Assert.assertEquals(body.getInt("responseCode"), 200);
        Assert.assertFalse(body.getList("products").isEmpty(), "Search returned no products");
    }

    @Test(description = "POST /searchProduct without the search parameter returns 400")
    public void searchWithoutParameterReturnsBadRequest() {
        JsonPath body = json(request().post("/searchProduct"));

        Assert.assertEquals(body.getInt("responseCode"), 400);
        Assert.assertEquals(body.getString("message"),
                "Bad request, search_product parameter is missing in POST request.");
    }
}