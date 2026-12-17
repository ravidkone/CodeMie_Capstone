package com.example.automation.pages;

import com.example.automation.core.BasePage;
import com.example.automation.core.ConfigReader;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    // NOTE: These locators are based on typical OrangeHRM DOM.
    // If your run shows different structure, share a snippet/screenshot and we will adjust.
    private final By usernameInput = By.xpath("//label[normalize-space()='Username']/ancestor::div[contains(@class,'oxd-input-group')]//input");
    private final By passwordInput = By.xpath("//label[normalize-space()='Password']/ancestor::div[contains(@class,'oxd-input-group')]//input");
    private final By loginButton = By.xpath("//button[@type='submit']");

    // Inline invalid login error
    private final By invalidCredentialsError = By.xpath("//*[normalize-space()='Invalid credentials']");

    // Required messages (scoped per input group)
    private final By usernameRequired = By.xpath("//label[normalize-space()='Username']/ancestor::div[contains(@class,'oxd-input-group')]//span[normalize-space()='Required']");
    private final By passwordRequired = By.xpath("//label[normalize-space()='Password']/ancestor::div[contains(@class,'oxd-input-group')]//span[normalize-space()='Required']");

    public void open() {
        String url = ConfigReader.requireNonBlank("baseUrl");
        driver().get(url);
        waitForVisible(loginButton);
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
        try {
            waitForVisible(invalidCredentialsError);
            return true;
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

    public String getInvalidCredentialsErrorText() {
        return getVisibleText(invalidCredentialsError);
    }

    public boolean isUsernameRequiredVisible() {
        return waitBriefly(usernameRequired);
    }

    public boolean isPasswordRequiredVisible() {
        return waitBriefly(passwordRequired);
    }

    private boolean waitBriefly(By locator) {
        try {
            waitForVisible(locator);
            return true;
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

    public boolean isTextPresentOnForm(String text) {
        // conservative search on page; if too broad in your UI, we will scope it to the form container
        return isPresent(By.xpath("//*[normalize-space()=" + escapeXPathLiteral(text) + "]"));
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
