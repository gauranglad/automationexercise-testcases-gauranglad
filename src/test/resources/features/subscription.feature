Feature: Subscription feature

  @sanity @regression
  Scenario: User should subscribe on email address
    Given I am on homepage
    When I scroll down to footer
    And I verify subscription heading "SUBSCRIPTION"
    And I enter email address to subscription field and click
    Then I verify "You have been successfully subscribed!" message
  @smoke @regression
  Scenario: User should subscribe on email address on cart page
    Given I am on homepage
    When I click on cart
    And I scroll down to footer
    And I verify subscription heading "SUBSCRIPTION"
    And I enter email address to subscription field and click
    Then I verify "You have been successfully subscribed!" message