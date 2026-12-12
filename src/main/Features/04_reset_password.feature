Feature: user should be able to reset his password

  Background:
    Given user navigate to login page

  # valid reset
  Scenario: user could reset password successfully
    When user click on forgetPassword
    Then user navigate to forgetPage and enter his email "bodymansour50@gmail.com"
    And user click on Recovery Button
    And password will be reset

  # invalid reset
  Scenario: user could not reset password with unregistered email
    When user click on forgetPassword
    Then user navigate to forgetPage and enter his email "user@example.com"
    And user click on Recovery Button
    And password will not be reset
