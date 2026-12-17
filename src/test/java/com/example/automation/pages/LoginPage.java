package com.example.automation.pages;

import com.example.automation.core.BasePage;
import com.example.automation.core.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends BasePage {

    // Locators verified against the OrangeHRM demo login page (oxd-input-group, orangehrm-login-container).
    private final By usernameInput = By.xpath("//label[normalize-space()='Username']/ancestor::div[contains(@class,'oxd-input-group')]//input");
    private final By passwordInput = By.xpath("//label[normalize-space()='Password']/ancestor::div[contains(@class,'oxd-input-group')]//input");
    private final By loginButton = By.xpath("//button[@type='submit']");

    // Inline invalid login error
    private final By invalidCredentialsError = By.xpath("//div[contains(@class,'orangehrm-login-error')]//*[normalize-space()='Invalid credentials']");

    // Required messages (scoped per input group)
    private final By usernameRequired = By.xpath("//label[normalize-space()='Username']/ancestor::div[contains(@class,'oxd-input-group')]//span[normalize-space()='Required']");
    private final By passwordRequired = By.xpath("//label[normalize-space()='Password']/ancestor::div[contains(@class,'oxd-input-group')]//span[normalize-space()='Required']");

    public void open() {
        String url = ConfigReader.requireNonBlank("baseUrl");
        driver().get(url);
        new WebDriverWait(driver(), Duration.ofSeconds(PAGE_LOAD_TIMEOUT_SECONDS))
                .until(ExpectedConditions.visibilityOfElementLocated(loginButton));
    }

    public void typeUsername(String username) {
        waitForVisible(usernameInput).clear();
        waitForVisible(usernameInput).sendKeys(username);
    }

    public void typePassword(String password) {
        waitForVisible(passwordInput).clear();
        waitForVisible(passwordInput).sendKeys(password);
    }

    public void clickLogin() {
        waitForClickable(loginButton).click();
    }

    public boolean isInvalidCredentialsErrorVisible() {
        return appearsWithin(invalidCredentialsError, APPEAR_TIMEOUT_SECONDS);
    }

    public String getInvalidCredentialsErrorText() {
        return getVisibleText(invalidCredentialsError);
    }

    private static final long PAGE_LOAD_TIMEOUT_SECONDS = 30;
    private static final long APPEAR_TIMEOUT_SECONDS = 10;
    private static final long ABSENCE_GRACE_SECONDS = 2;

    public boolean isUsernameRequiredVisible() {
        return appearsWithin(usernameRequired, APPEAR_TIMEOUT_SECONDS);
    }

    public boolean isPasswordRequiredVisible() {
        return appearsWithin(passwordRequired, APPEAR_TIMEOUT_SECONDS);
    }

    public boolean isUsernameRequiredAbsent() {
        return !appearsWithin(usernameRequired, ABSENCE_GRACE_SECONDS);
    }

    public boolean isPasswordRequiredAbsent() {
        return !appearsWithin(passwordRequired, ABSENCE_GRACE_SECONDS);
    }

    private boolean appearsWithin(By locator, long seconds) {
        try {
            new WebDriverWait(driver(), Duration.ofSeconds(seconds))
                    .until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    // Matches the text anywhere inside the login container (form + inline error area), even if split across child elements.
    public boolean isTextPresentInLoginArea(String text) {
        return isPresent(By.xpath("//div[contains(@class,'orangehrm-login-container')][contains(normalize-space(.)," + escapeXPathLiteral(text) + ")]"));
    }

    // Helper to safely place text in XPath literal
    private String escapeXPathLiteral(String s) {
        if (!s.contains("'")) {
            return "'" + s + "'";
        }
        if (!s.contains("\"")) {
            return "\"" + s + "\"";
        }
        // contains both ' and "
        String[] parts = s.split("'");
        StringBuilder sb = new StringBuilder("concat(");
        for (int i = 0; i < parts.length; i++) {
            sb.append("'").append(parts[i]).append("'");
            if (i < parts.length - 1) sb.append(", \"'\", ");
        }
        sb.append(")");
        return sb.toString();
    }
}
