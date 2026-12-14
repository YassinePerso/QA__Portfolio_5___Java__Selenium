package com.yassine.qa.core;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

/** One new browser per test, closed after it. */
public abstract class BaseTest {

    protected WebDriver driver;

    @BeforeEach
    void openBrowser() {
        driver = DriverFactory.create();
    }

    @AfterEach
    void closeBrowser() {
        driver.quit();
    }
}
