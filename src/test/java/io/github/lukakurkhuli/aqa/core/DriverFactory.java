package io.github.lukakurkhuli.aqa.core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public final class DriverFactory {
    private DriverFactory() {}

    public static WebDriver create() {
        String browser = Config.browser().toLowerCase();
        if (!browser.equals("chrome")) {
            throw new IllegalArgumentException("Only 'chrome' is supported in this demo. Provided: " + browser);
        }
        return chrome();
    }

    private static WebDriver chrome() {
        ChromeOptions options = new ChromeOptions();
        if (Config.headless()) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1365,900");
        return new ChromeDriver(options);
    }
}

