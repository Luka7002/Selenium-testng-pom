package io.github.lukakurkhuli.aqa.pages;

import io.github.lukakurkhuli.aqa.core.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By error = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        driver.get(Config.baseUrl());
        return this;
    }

    public InventoryPage loginAs(String user, String pass) {
        el(username).clear();
        el(username).sendKeys(user);
        el(password).clear();
        el(password).sendKeys(pass);
        click(loginButton);
        return new InventoryPage(driver);
    }

    public String errorText() {
        return el(error).getText();
    }
}

