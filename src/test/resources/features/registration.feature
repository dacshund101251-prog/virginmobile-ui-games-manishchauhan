Feature: Join to casino feature
  As a user
  I want to join the casino
  So that I can play games and enjoy rewards

  @Sanity
  Scenario: User joins the casino successfully
    Given I am on the home page
    When I click on the "Join Now" button
    And I fill the wrong email field
    And I create your account button
    Then I verify "Please enter a valid email address." message is displayed
