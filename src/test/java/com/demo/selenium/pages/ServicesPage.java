package com.demo.selenium.pages;

import org.openqa.selenium.*;

public class ServicesPage extends BasePage {
    public ServicesPage(WebDriver driver) {
        super(driver);
    }

    public void create(String code) {
        fill("code", code);
        fill("name", "Clinic Test");
        fill("fee", "10000");
        fill("quota", "10");
        fill("department", "Test");
        submitAndWait(field("btn-save"));
    }

    public java.util.List<WebElement> rows(String code) {
        return driver.findElements(By.xpath("//table[@id='service-table']//tr[td[normalize-space(.)='" + code + "']]"));
    }

    public String edit(String code) {
        WebElement button = rows(code).get(0).findElement(By.cssSelector(".btn-edit"));
        String id = button.getAttribute("id").substring("btn-edit-".length());
        button.click();
        return id;
    }

    public void rename() {
        fill("name", "Clinic Updated");
        submitAndWait(field("btn-save"));
    }

    public void delete(String code) {
        submitAndWait(rows(code).get(0).findElement(By.cssSelector("[id^=btn-delete]")));
    }

    public void search(String keyword) {
        fill("search-input", keyword);
        submitAndWait(field("btn-search"));
    }
}
