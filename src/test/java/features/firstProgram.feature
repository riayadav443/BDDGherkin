Feature: Application Login

  Background:
    Given setup the entries in database
    When launch the browser from config variables
    Then hit the home page URL of banking site

@SmokeTest
Scenario: Admin Page default login

Given User is on NetBanking landing page
When User login into application with "admin" and password "1234"
Then Home Page is displayed
And Cards are displayed

  #Reusable
  @RegressionTest
  Scenario: User Page default login

    Given User is on NetBanking landing page
    When User login into application with "user" and password "0987"
    Then Home Page is displayed
    And Cards are displayed

@SmokeTest
  Scenario Outline: Mortgage User Page default login

    Given User is on NetBanking landing page
    When User login into application with "<Username>" and "<Password>" combination
    Then Home Page is displayed
    And Cards are displayed

    Examples:
      | Username | Password|
      | ria      | 1234    |
      | ajay     | 0987    |

@RegressionTest
  Scenario: User Page default login

    Given User is on Practice landing page
    When User Sign up into application
    |Rahul|
    |Shetty|
    |contact@email.com|
    |12345678910      |
    Then Home Page is displayed
    And Cards are displayed