package com.zeenath.qa.api;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

/**
 * Reusable API calls. UI tests also use this to create and delete their test users.
 */
public class ApiClient {

    public static final String BASE_URI = "https://automationexercise.com/api";

    public static RequestSpecification request() {
        return given().baseUri(BASE_URI);
    }

    /** This API returns JSON as plain text, so the body is parsed directly. */
    public static JsonPath json(Response response) {
        return JsonPath.from(response.asString());
    }

    public static Response createAccount(TestUser user) {
        return request()
                .formParam("name", user.name())
                .formParam("email", user.email())
                .formParam("password", user.password())
                .formParam("title", "Mrs")
                .formParam("birth_date", "10")
                .formParam("birth_month", "May")
                .formParam("birth_year", "2002")
                .formParam("firstname", "Zeenath")
                .formParam("lastname", "Tester")
                .formParam("company", "QA Portfolio")
                .formParam("address1", "123 Test Street")
                .formParam("address2", "Apartment 4")
                .formParam("country", "India")
                .formParam("zipcode", "10100")
                .formParam("state", "Western")
                .formParam("city", "Colombo")
                .formParam("mobile_number", "0771234567")
                .post("/createAccount");
    }

    public static Response deleteAccount(TestUser user) {
        return request()
                .formParam("email", user.email())
                .formParam("password", user.password())
                .delete("/deleteAccount");
    }

    public static Response verifyLogin(String email, String password) {
        return request()
                .formParam("email", email)
                .formParam("password", password)
                .post("/verifyLogin");
    }

    /** Creates a fresh user through the API, so every test run starts with clean test data. */
    public static TestUser createFreshUser() {
        TestUser user = TestUser.random();
        Response response = createAccount(user);
        if (json(response).getInt("responseCode") != 201) {
            throw new IllegalStateException("Could not create test user: " + response.asString());
        }
        return user;
    }
}