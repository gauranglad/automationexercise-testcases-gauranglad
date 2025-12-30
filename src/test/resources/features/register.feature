@Register
Feature: Register

  @sanity @regression
  Scenario: User should create account successfully
    Given I am on homepage
    When I click on register link
    And I verify "New User Signup!" is visible
    And I enter Name "name" email "email" and click on signup button
    And I verify "ENTER ACCOUNT INFORMATION" is visible on registration page
    And I enter user details firstName lastname company name address country state city zipcode and mobile number

  @smoke @regression
  Scenario: User should not register with existing email
    Given I am on homepage
    When I click on register link
    And I verify "New User Signup!" is visible
    And I enter Name "name" already register email "email" and click on signup button
    Then I verify error message "Email Address already exist!" is display