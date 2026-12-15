package com.yassine.qa.cases.s1_sync;

import com.yassine.qa.core.BaseTest;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;

/** S1-01: the text is in the page from the start, but hidden. Wait until it is visible. */
class DynamicLoadingHiddenTest extends BaseTest {

    @Test
    void textAppearsAfterStart() {
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

        driver.findElement(By.cssSelector("#start button")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#finish h4"))).getText();

        assertThat(text).isEqualTo("Hello World!");
    }
}
