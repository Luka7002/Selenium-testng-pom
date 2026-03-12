package io.github.lukakurkhuli.aqa.tests;

import io.github.lukakurkhuli.aqa.core.BaseUiTest;
import io.github.lukakurkhuli.aqa.pages.InventoryPage;
import io.github.lukakurkhuli.aqa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseUiTest {

    @Test
    public void userCanLogin_withValidCredentials() {
        InventoryPage inventory = new LoginPage(driver)
                .open()
                .loginAs("standard_user", "secret_sauce");

        Assert.assertEquals(inventory.title(), "Products");
    }

    @Test
    public void userSeesError_withInvalidPassword() {
        LoginPage login = new LoginPage(driver).open();
        login.loginAs("standard_user", "wrong_password");

        Assert.assertTrue(login.errorText().toLowerCase().contains("username and password do not match"),
                "Expected a login error message");
    }
}

