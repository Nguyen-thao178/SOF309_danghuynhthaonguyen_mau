package com.demo.selenium.pages;

import org.openqa.selenium.*;

public class BasePage {
    protected final WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement field(String id) {
        return driver.findElement(By.id(id));
    }

    protected void fill(String id, String value) {
        field(id).clear();
        field(id).sendKeys(value);
    }

    protected void submitAndWait(WebElement button) {
        button.click();
        new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(8))
                .until(org.openqa.selenium.support.ui.ExpectedConditions.stalenessOf(button));
    }

    public boolean hasError() {
        return !field("error-msg").getText().isBlank();
    }
}
