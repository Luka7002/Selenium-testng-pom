package io.github.lukakurkhuli.aqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class InventoryPage extends BasePage {
    private final By pageTitle = By.cssSelector("[data-test='title']");
    private final By cartLink = By.cssSelector("[data-test='shopping-cart-link']");

    private final By addBackpack = By.id("add-to-cart-sauce-labs-backpack");
    private final By removeBackpack = By.id("remove-sauce-labs-backpack");

    public InventoryPage(WebDriver driver) {
        super(driver);
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle));
    }

    public String title() {
        return el(pageTitle).getText();
    }

    public InventoryPage addBackpackToCart() {
        click(addBackpack);
        wait.until(ExpectedConditions.visibilityOfElementLocated(removeBackpack));
        return this;
    }

    public CartPage openCart() {
        click(cartLink);
        return new CartPage(driver);
    }
}

