package io.github.lukakurkhuli.aqa.tests;

import io.github.lukakurkhuli.aqa.core.BaseUiTest;
import io.github.lukakurkhuli.aqa.pages.CartPage;
import io.github.lukakurkhuli.aqa.pages.InventoryPage;
import io.github.lukakurkhuli.aqa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseUiTest {

    @Test
    public void userCanAddItemToCart() {
        InventoryPage inventory = new LoginPage(driver)
                .open()
                .loginAs("standard_user", "secret_sauce");

        CartPage cart = inventory
                .addBackpackToCart()
                .openCart();

        Assert.assertEquals(cart.title(), "Your Cart");
        Assert.assertEquals(cart.firstItemName(), "Sauce Labs Backpack");
    }
}

