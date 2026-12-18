package com.demo.selenium.tests;

import com.demo.AppServer;
import com.demo.selenium.pages.*;
import org.apache.catalina.startup.Tomcat;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.edge.*;
import java.nio.file.Files;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;

class ClinicSeleniumTest {
    static Tomcat server;
    static String base;
    WebDriver driver;
    LoginPage login;
    ServicesPage services;
    String token = UUID.randomUUID().toString().substring(0, 8);
    String code = "DV-" + token.toUpperCase();

    @BeforeAll
    static void start() throws Exception {
        server = AppServer.createAndStart(0);
        base = "http://localhost:" + server.getConnector().getLocalPort();
    }

    @AfterAll
    static void stop() throws Exception {
        if (server != null) {
            server.stop();
            server.destroy();
        }
    }

    @BeforeEach
    void open() {
        String[] args = {"--headless=new", "--window-size=1440,1000"};
        driver = "edge".equals(System.getProperty("browser"))
                ? new EdgeDriver(new EdgeOptions().addArguments(args))
                : new ChromeDriver(new ChromeOptions().addArguments(args));
        driver.get(base + "/login");
        login = new LoginPage(driver);
        services = new ServicesPage(driver);
    }

    @AfterEach
    void capture(TestInfo info) throws Exception {
        if (driver == null) return;
        try {
            var dir = Files.createDirectories(java.nio.file.Path.of("target/screenshots"));
            Files.write(dir.resolve(info.getTestMethod().orElseThrow().getName() + ".png"),
                    ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES));
        } finally {
            driver.quit();
        }
    }

    @Test
    void TC_SE_01() {
        login.submit("Admin123");
        assertTrue(driver.getCurrentUrl().endsWith("/services"));
        assertTrue(login.field("welcome-user").getText().contains("admin"));
    }

    @Test
    void TC_SE_02() {
        login.submit("wrong");
        assertTrue(login.hasError());
    }

    @Test
    void TC_SE_03() {
        driver.get(base + "/register");
        RegisterPage register = new RegisterPage(driver);
        register.submit("u" + token, "Admin123");
        assertTrue(driver.getCurrentUrl().endsWith("/login?registered=true"));
    }

    @Test
    void TC_SE_04() {
        driver.get(base + "/register");
        RegisterPage register = new RegisterPage(driver);
        register.submit("u" + token, "wrong");
        assertTrue(register.hasError());
    }

    @Test
    void TC_SE_05() {
        login.submit("Admin123");
        services.create(code);
        assertEquals(1, services.rows(code).size());
    }

    @Test
    void TC_SE_06() {
        login.submit("Admin123");
        services.create(code);
        String id = services.edit(code);
        assertEquals(id, services.field("service-id").getDomProperty("value"));
        services.rename();
        assertEquals(1, services.rows(code).size());
        assertTrue(services.rows(code).get(0).getText().contains("Clinic Updated"), services.rows(code).get(0).getText());
        assertEquals(id, services.edit(code));
    }

    @Test
    void TC_SE_07() {
        login.submit("Admin123");
        services.create(code);
        assertEquals(1, services.rows(code).size());
        services.delete(code);
        driver.get(base + "/services");
        assertTrue(services.rows(code).isEmpty());
    }

    @Test
    void TC_SE_08() {
        login.submit("Admin123");
        services.create(code);
        services.search(code.toLowerCase());
        assertEquals(1, services.rows(code).size());
        assertTrue(services.rows("DV-001").isEmpty());
    }
}
