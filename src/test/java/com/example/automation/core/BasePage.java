package com.example.automation.core;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BasePage {

    protected WebDriver driver() {
        return DriverFactory.getDriver();
    }

    protected WebDriverWait wait10() {
        return new WebDriverWait(driver(), Duration.ofSeconds(10));
    }

    protected WebElement waitForVisible(By locator) {
        return wait10().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitForClickable(By locator) {
        return wait10().until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected boolean isPresent(By locator) {
        return !driver().findElements(locator).isEmpty();
    }

    protected String getVisibleText(By locator) {
        return waitForVisible(locator).getText().trim();
    }
}
