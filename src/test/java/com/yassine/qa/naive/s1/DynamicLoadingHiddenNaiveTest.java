package com.yassine.qa.naive.s1;

import com.yassine.qa.core.BaseTest;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Tag;
import org.openqa.selenium.By;

import static org.assertj.core.api.Assertions.assertThat;

/** S1-01 naive: reads the text right after the click, without waiting. */
@Tag("naive")
class DynamicLoadingHiddenNaiveTest extends BaseTest {

    @RepeatedTest(50)
    void textAppearsAfterStart() {
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

        driver.findElement(By.cssSelector("#start button")).click();
        String text = driver.findElement(By.cssSelector("#finish h4")).getText();

        assertThat(text).isEqualTo("Hello World!");
    }
}
