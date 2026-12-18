package com.demo.selenium.pages;

import org.openqa.selenium.*;

public class RegisterPage extends BasePage {
    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void submit(String user, String confirm) {
        fill("username", user);
        fill("email", user + "@test.vn");
        fill("password", "Admin123");
        fill("confirmPassword", confirm);
        submitAndWait(field("btn-register"));
    }
}
