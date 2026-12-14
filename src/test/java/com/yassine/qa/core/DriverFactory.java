package com.yassine.qa.core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/** Opens the browser chosen with -Dbrowser=chrome|firefox (chrome by default). */
public final class DriverFactory {

    private static final boolean HEADLESS = System.getenv("CI") != null; // GitHub has no screen

    private DriverFactory() {
    }

    public static WebDriver create() {
        String browser = System.getProperty("browser", "chrome");
        if (browser.equals("chrome")) {
            return chrome();
        }
        if (browser.equals("firefox")) {
            return firefox();
        }
        throw new IllegalArgumentException("Unknown browser: " + browser);
    }

    private static WebDriver chrome() {
        ChromeOptions options = new ChromeOptions();
        if (HEADLESS) {
            options.addArguments("--headless=new");
        }
        return new ChromeDriver(options);
    }

    private static WebDriver firefox() {
        FirefoxOptions options = new FirefoxOptions();
        if (HEADLESS) {
            options.addArguments("-headless");
        }
        return new FirefoxDriver(options);
    }
}
