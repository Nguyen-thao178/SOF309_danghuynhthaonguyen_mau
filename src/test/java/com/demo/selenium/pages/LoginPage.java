package com.demo.selenium.pages;

import org.openqa.selenium.*;

public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void submit(String password) {
        fill("username", "admin");
        fill("password", password);
        submitAndWait(field("btn-login"));
    }
}
