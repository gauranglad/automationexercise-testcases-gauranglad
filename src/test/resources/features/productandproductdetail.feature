Feature: Product and Product Detail Feature

  @sanity @regression
  Scenario: User should navigate to product and product detail page
    Given  I am on homepage
    When I click on products link button
    And I navigate to all products page
    And I click on view product on first product
    And I navigate to product detail page
    Then I verify product details are display

  @smoke @regression
  Scenario Outline: User should get the product when search on products page
    Given  I am on homepage
    When I click on products link button
    And I navigate to all products page
    And I search product "<Product>"
    Then I verify search product "<Product>" is display
    Examples:
      | Product          |
      | Blue Top         |
      | Men Tshirt       |
      | Sleeveless Dress |
      | Stylish Dress    |
      | Winter Top       |
      | Summer White Top |