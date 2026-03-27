Feature: Application Login

  Background:
    When launch the browser from config variables
    Then hit the home page URL of banking site
    #// Before-> Background-> Scenario-> After

  @RegressionTest @NetBanking
  Scenario: User Page default login

    Given User is on NetBanking landing page
    When User login into application with "user" and password "0987"
    Then Home Page is displayed
    And Cards are displayed

  @SmokeTest @RegressionTest @Mortgage
  Scenario Outline: Mortgage User Page default login

    Given User is on NetBanking landing page
    When User login into application with "<Username>" and "<Password>" combination
    Then Home Page is displayed
    And Cards are displayed

    Examples:
      | Username | Password|
      | ria      | 1234    |
      | ajay     | 0987    |
