package com.zeenath.qa.tests.ui;

import com.zeenath.qa.api.ApiClient;
import com.zeenath.qa.api.TestUser;
import com.zeenath.qa.base.BaseTest;
import com.zeenath.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    private TestUser user;

    @BeforeClass
    public void createTestUser() {
        // Test data is created through the API, so the UI tests start with a fresh user every run
        user = ApiClient.createFreshUser();
    }

    @AfterClass(alwaysRun = true)
    public void deleteTestUser() {
        if (user != null) {
            ApiClient.deleteAccount(user);
        }
    }

    @Test(description = "A registered user can log in")
    public void validUserCanLogIn() {
        LoginPage loginPage = new LoginPage(driver).open();
        loginPage.login(user.email(), user.password());

        Assert.assertTrue(loginPage.getLoggedInText().contains(user.name()),
                "Logged-in name not shown after login");
    }

    @Test(description = "A wrong password shows an error message")
    public void wrongPasswordShowsError() {
        LoginPage loginPage = new LoginPage(driver).open();
        loginPage.login(user.email(), "WrongPass123");

        Assert.assertEquals(loginPage.getLoginError(), "Your email or password is incorrect!");
    }

    @Test(description = "A logged-in user can log out")
    public void userCanLogOut() {
        LoginPage loginPage = new LoginPage(driver).open();
        loginPage.login(user.email(), user.password());
        loginPage.getLoggedInText();
        loginPage.logout();

        Assert.assertTrue(driver.getCurrentUrl().contains("/login"), "Not returned to the login page");
        Assert.assertTrue(loginPage.isLoginFormVisible(), "Login form not shown after logout");
    }

    @Test(description = "Signing up with an existing email shows an error")
    public void existingEmailCannotSignUpAgain() {
        LoginPage loginPage = new LoginPage(driver).open();
        loginPage.signup("Another User", user.email());

        Assert.assertEquals(loginPage.getSignupError(), "Email Address already exist!");
    }
}