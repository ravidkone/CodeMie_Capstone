@ENH-04 @SCRUM-9
Feature: Generic invalid credentials error message on login

  # R1: any failed login shows exactly "Invalid credentials".
  # R2: never show "Invalid username" or "Incorrect password".
  # R3: required-field validation unchanged.

  Background:
    Given I am on the OrangeHRM login page

  @regression
  Scenario: Invalid password for valid username shows generic invalid credentials message
    When I attempt to login with valid username and invalid password
    Then I should see the inline login error message exactly "Invalid credentials"
    And I should not see login error messages "Invalid username" or "Incorrect password"

  @regression
  Scenario: Invalid username with valid password shows generic invalid credentials message
    When I attempt to login with invalid username and valid password
    Then I should see the inline login error message exactly "Invalid credentials"
    And I should not see login error messages "Invalid username" or "Incorrect password"

  @regression
  Scenario: Invalid username and invalid password shows generic invalid credentials message
    When I attempt to login with invalid username and invalid password
    Then I should see the inline login error message exactly "Invalid credentials"
    And I should not see login error messages "Invalid username" or "Incorrect password"

  @regression
  Scenario: Both fields empty shows Required under both fields
    When I click Login on the login form
    Then I should see "Required" under the Username field
    And I should see "Required" under the Password field

  @regression
  Scenario: Username empty only shows Required only under Username
    When I enter only password on the login form
    And I click Login on the login form
    Then I should see "Required" under the Username field
    And I should not see "Required" under the Password field

  @regression
  Scenario: Password empty only shows Required only under Password
    When I enter only username on the login form
    And I click Login on the login form
    Then I should see "Required" under the Password field
    And I should not see "Required" under the Username field
