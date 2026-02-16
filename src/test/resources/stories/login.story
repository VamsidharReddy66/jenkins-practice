Feature: Login Feature

@smoke @critical @positive
Scenario: Valid Login
Given user navigates to login page
When user enters username "tomsmith" and password "SuperSecretPassword!"
And user clicks on login button
Then user should see dashboard


@regression @negative
Scenario Outline: Invalid Login
Given user navigates to login page
When user enters username "<username>" and password "<password>"
And user clicks on login button
Then user should see login error

Examples:
| username   | password             |
| tomsmith   | wrongPassword        |
| wrongUser  | SuperSecretPassword! |


@smoke @negative
Scenario: Empty Credentials
Given user navigates to login page
When user clicks on login button
Then user should see login error
