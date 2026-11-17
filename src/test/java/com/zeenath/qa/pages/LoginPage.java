package com.zeenath.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    private final By loginEmail = By.cssSelector("input[data-qa='login-email']");
    private final By loginPassword = By.cssSelector("input[data-qa='login-password']");
    private final By loginButton = By.cssSelector("button[data-qa='login-button']");
    private final By loginError = By.xpath("//form[@action='/login']//p");

    private final By signupName = By.cssSelector("input[data-qa='signup-name']");
    private final By signupEmail = By.cssSelector("input[data-qa='signup-email']");
    private final By signupButton = By.cssSelector("button[data-qa='signup-button']");
    private final By signupError = By.xpath("//form[@action='/signup']//p");

    private final By loggedInAs = By.xpath("//a[contains(., 'Logged in as')]");
    private final By logoutLink = By.cssSelector("a[href='/logout']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        driver.get(BASE_URL + "/login");
        waitVisible(loginEmail);
        return this;
    }

    public void login(String email, String password) {
        type(loginEmail, email);
        type(loginPassword, password);
        click(loginButton);
    }

    public String getLoginError() {
        return textOf(loginError);
    }

    public void signup(String name, String email) {
        type(signupName, name);
        type(signupEmail, email);
        click(signupButton);
    }

    public String getSignupError() {
        return textOf(signupError);
    }

    public String getLoggedInText() {
        return textOf(loggedInAs);
    }

    public void logout() {
        click(logoutLink);
        wait.until(ExpectedConditions.urlContains("/login"));
    }

    public boolean isLoginFormVisible() {
        return isVisible(loginEmail);
    }
}