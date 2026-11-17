package com.zeenath.qa.tests.api;

import com.zeenath.qa.api.ApiClient;
import com.zeenath.qa.api.TestUser;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static com.zeenath.qa.api.ApiClient.json;
import static com.zeenath.qa.api.ApiClient.request;

public class AccountApiTests {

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

    @Test(description = "Valid email and password: user exists")
    public void verifyLoginWithValidDetails() {
        JsonPath body = json(ApiClient.verifyLogin(user.email(), user.password()));

        Assert.assertEquals(body.getInt("responseCode"), 200);
        Assert.assertEquals(body.getString("message"), "User exists!");
    }

    @Test(description = "Wrong password: user not found")
    public void verifyLoginWithWrongPassword() {
        JsonPath body = json(ApiClient.verifyLogin(user.email(), "WrongPass123"));

        Assert.assertEquals(body.getInt("responseCode"), 404);
        Assert.assertEquals(body.getString("message"), "User not found!");
    }

    @Test(description = "Missing email parameter returns 400")
    public void verifyLoginWithoutEmail() {
        JsonPath body = json(request().formParam("password", user.password()).post("/verifyLogin"));

        Assert.assertEquals(body.getInt("responseCode"), 400);
        Assert.assertEquals(body.getString("message"),
                "Bad request, email or password parameter is missing in POST request.");
    }

    @Test(description = "DELETE /verifyLogin is not supported")
    public void deleteToVerifyLoginIsNotSupported() {
        JsonPath body = json(request().delete("/verifyLogin"));

        Assert.assertEquals(body.getInt("responseCode"), 405);
        Assert.assertEquals(body.getString("message"), "This request method is not supported.");
    }

    @Test(description = "GET user details by email returns the right user")
    public void getUserDetailsByEmail() {
        JsonPath body = json(request().queryParam("email", user.email()).get("/getUserDetailByEmail"));

        Assert.assertEquals(body.getInt("responseCode"), 200);
        Assert.assertEquals(body.getString("user.email"), user.email());
        Assert.assertEquals(body.getString("user.name"), user.name());
    }

    @Test(description = "Full account lifecycle: create, delete, then login fails")
    public void accountLifecycle() {
        TestUser newUser = TestUser.random();

        JsonPath created = json(ApiClient.createAccount(newUser));
        Assert.assertEquals(created.getInt("responseCode"), 201);
        Assert.assertEquals(created.getString("message"), "User created!");

        JsonPath deleted = json(ApiClient.deleteAccount(newUser));
        Assert.assertEquals(deleted.getInt("responseCode"), 200);
        Assert.assertEquals(deleted.getString("message"), "Account deleted!");

        JsonPath login = json(ApiClient.verifyLogin(newUser.email(), newUser.password()));
        Assert.assertEquals(login.getInt("responseCode"), 404, "Deleted user can still log in");
    }
}