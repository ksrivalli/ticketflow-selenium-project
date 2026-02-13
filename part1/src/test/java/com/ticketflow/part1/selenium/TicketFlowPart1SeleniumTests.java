package com.ticketflow.part1.selenium;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

class TicketFlowPart1SeleniumTests extends BaseSeleniumTest {

    @Test
    void loginAndLogoutShouldWork() {
        login("user", "user123");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ticket-table")));
        pause();

        driver.findElement(By.id("logout-button")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-button")));
        pause();

        assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    @Test
    void ticketCreationShouldSucceed() {
        login("user", "user123");
        wait.until(ExpectedConditions.elementToBeClickable(By.id("new-ticket-link"))).click();
        pause();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ticket-form")));
        driver.findElement(By.id("title")).sendKeys("VPN access request");
        pause();
        driver.findElement(By.id("description")).sendKeys("Unable to access corporate VPN from home network.");
        pause();
        driver.findElement(By.id("category")).sendKeys("NETWORK");
        pause();
        driver.findElement(By.id("priority")).sendKeys("HIGH");
        pause();
        driver.findElement(By.id("create-ticket-btn")).click();
        pause();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".alert-success")));
        pause();
        assertTrue(driver.getPageSource().contains("Ticket created successfully."));
        assertTrue(driver.getPageSource().contains("VPN access request"));
    }

    @Test
    void mandatoryFieldValidationShouldShowErrors() {
        login("user", "user123");
        wait.until(ExpectedConditions.elementToBeClickable(By.id("new-ticket-link"))).click();
        pause();

        wait.until(ExpectedConditions.elementToBeClickable(By.id("create-ticket-btn"))).click();
        pause();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error")));
        pause();

        String page = driver.getPageSource();
        assertTrue(page.contains("Title is required"));
        assertTrue(page.contains("Description is required"));
        assertTrue(page.contains("Category is required"));
        assertTrue(page.contains("Priority is required"));
    }

    @Test
    void userShouldOnlySeeOwnTickets() {
        login("user", "user123");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ticket-table")));
        pause();

        String page = driver.getPageSource();
        assertTrue(page.contains("Email not syncing"));
        assertFalse(page.contains("Laptop battery issue"));
    }

    @Test
    void unauthorizedRoleShouldBeBlockedFromTicketCreation() {
        login("agent", "agent123");
        pause();
        driver.get(baseUrl + "/tickets/new");
        pause();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h2")));
        pause();
        assertTrue(driver.getPageSource().contains("Access Denied"));
    }
}
