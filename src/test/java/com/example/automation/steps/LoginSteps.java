package com.example.automation.steps;

import com.example.automation.core.ConfigReader;
import com.example.automation.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class LoginSteps {

    private final LoginPage loginPage = new LoginPage();

    @Given("I am on the OrangeHRM login page")
    public void iAmOnTheOrangeHrmLoginPage() {
        loginPage.open();
    }

    @When("I attempt to login with valid username and invalid password")
    public void iAttemptToLoginWithValidUsernameAndInvalidPassword() {
        loginPage.typeUsername(ConfigReader.requireNonBlank("valid.username"));
        loginPage.typePassword(ConfigReader.requireNonBlank("invalid.password"));
        loginPage.clickLogin();
    }

    @When("I attempt to login with invalid username and invalid password")
    public void iAttemptToLoginWithInvalidUsernameAndInvalidPassword() {
        loginPage.typeUsername(ConfigReader.requireNonBlank("invalid.username"));
        loginPage.typePassword(ConfigReader.requireNonBlank("invalid.password"));
        loginPage.clickLogin();
    }

    @When("I click Login on the login form")
    public void iClickLoginOnTheLoginForm() {
        loginPage.clickLogin();
    }

    @When("I enter only password on the login form")
    public void iEnterOnlyPasswordOnTheLoginForm() {
        loginPage.typePassword(ConfigReader.requireNonBlank("valid.password"));
        // username intentionally empty
    }

    @When("I enter only username on the login form")
    public void iEnterOnlyUsernameOnTheLoginForm() {
        loginPage.typeUsername(ConfigReader.requireNonBlank("valid.username"));
        // password intentionally empty
    }

    @Then("I should see the inline login error message exactly {string}")
    public void iShouldSeeTheInlineLoginErrorMessageExactly(String expected) {
        Assertions.assertTrue(loginPage.isInvalidCredentialsErrorVisible(),
                "Expected inline login error to be visible, but it was not found.");

        String actual = loginPage.getInvalidCredentialsErrorText();
        Assertions.assertEquals(expected, actual, "Inline login error text mismatch.");
    }

    @Then("I should not see login error messages {string} or {string}")
    public void iShouldNotSeeLoginErrorMessagesOr(String forbidden1, String forbidden2) {
        Assertions.assertFalse(loginPage.isTextPresentOnForm(forbidden1),
                "Forbidden error text is present: " + forbidden1);
        Assertions.assertFalse(loginPage.isTextPresentOnForm(forbidden2),
                "Forbidden error text is present: " + forbidden2);
    }

    @Then("I should see {string} under the Username field")
    public void iShouldSeeUnderTheUsernameField(String expected) {
        Assertions.assertEquals("Required", expected, "This step currently supports only 'Required' validation.");
        Assertions.assertTrue(loginPage.isUsernameRequiredVisible(), "Expected 'Required' under Username, but not found.");
    }

    @Then("I should see {string} under the Password field")
    public void iShouldSeeUnderThePasswordField(String expected) {
        Assertions.assertEquals("Required", expected, "This step currently supports only 'Required' validation.");
        Assertions.assertTrue(loginPage.isPasswordRequiredVisible(), "Expected 'Required' under Password, but not found.");
    }

    @Then("I should not see {string} under the Username field")
    public void iShouldNotSeeUnderTheUsernameField(String expected) {
        Assertions.assertEquals("Required", expected, "This step currently supports only 'Required' validation.");
        Assertions.assertFalse(loginPage.isUsernameRequiredVisible(), "Did not expect 'Required' under Username, but it was found.");
    }

    @Then("I should not see {string} under the Password field")
    public void iShouldNotSeeUnderThePasswordField(String expected) {
        Assertions.assertEquals("Required", expected, "This step currently supports only 'Required' validation.");
        Assertions.assertFalse(loginPage.isPasswordRequiredVisible(), "Did not expect 'Required' under Password, but it was found.");
    }
}
