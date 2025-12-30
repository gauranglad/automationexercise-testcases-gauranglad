Feature: Login Feature
  In Order to perform successful login
  As a User
  I have to enter correct username and password

  @sanity @regression
  Scenario: User should navigate to login page successfully
    Given I am on homepage
    When I click on login link
    And I verify loginPage "Login to your account" is visible
    And I enter email address and password and click on login button

  @smoke @regression
  Scenario: User should not login with incorrect email and password
    Given I am on homepage
    When I click on login link
    And  I verify loginPage "Login to your account" is visible
    And I enter invalid email address and password and click on login button
    Then I verify error message "Your email or password is incorrect!" is visible

@regression
  Scenario: User Should login and Logout successfully
    Given I am on homepage
    When I click on login link
    And I verify loginPage "Login to your account" is visible
    And I enter email address and password and click on login button
    And I click on logout link
    Then I successfully logout and navigate to login page
