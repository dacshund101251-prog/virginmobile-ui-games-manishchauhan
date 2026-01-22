Feature: Home page tab menu navigation
  As a user
  I want to navigate through the home page tab menu
  So that I can access different sections of the website

  Scenario Outline: Navigate to different sections via tab menu
    Given I am on the home page
    When I click on the tab "<tab>" in the menu
    Then I should be redirected to the "<page>" page
    Examples:
      | tab             | page                                        |
      | Online Slots    | Play Exclusive Games                        |
      | Live Casino     | Live Blackjack Games                        |
      | Casino          | Play Online Casino Games                    |
      | Slingo          | Enjoy the World of Slingo with Virgin Games |
      | Online Bingo    | Play 90-ball Bingo Online                   |
      | Free Games      | Experience Exclusive Free Games             |
      | All games       | Online Slots                                |
      | Blog            | Welcome to the Virgin Games Blog            |
      | Red Hot Rewards | Red-Hot Rewards                             |