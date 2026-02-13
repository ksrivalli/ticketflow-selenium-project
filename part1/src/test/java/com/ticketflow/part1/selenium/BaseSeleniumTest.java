package com.ticketflow.part1.selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInstance;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

@TestInstance(TestInstance.Lifecycle.PER_METHOD)
public abstract class BaseSeleniumTest {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected String baseUrl;
    protected long stepDelayMs;

    @BeforeEach
    void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1400,1000", "--disable-gpu");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        baseUrl = System.getProperty("selenium.base-url", "http://localhost:8080");
        stepDelayMs = Long.parseLong(System.getProperty("selenium.step-delay-ms", "0"));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    protected void login(String username, String password) {
        driver.get(baseUrl + "/login");
        pause();
        driver.findElement(org.openqa.selenium.By.id("username")).sendKeys(username);
        pause();
        driver.findElement(org.openqa.selenium.By.id("password")).sendKeys(password);
        pause();
        driver.findElement(org.openqa.selenium.By.id("login-button")).click();
        pause();
    }

    protected void pause() {
        if (stepDelayMs <= 0) {
            return;
        }
        try {
            Thread.sleep(stepDelayMs);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }
}
