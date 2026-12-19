
@Functional @smoke @regression

Feature: Login Function Test

# Background: only use background for multiple scenarios

@Positive @Negative @TC_#_JIRA

Scenario Outline: As a User, need to test login function with credentials

Given Open the Browser

And Go to application

When User able to go to login page

And put user "<User>"

And put Password "<Password>"

And click login btn

Then user able to validate login success or failed based on "<User>" and "<Password>"

And close all browser

Examples:

| User        | Password       |
| USER_NAME   | PASSWORD       |
| USER_INVALID| PASSWORD       |
| USER_NAME   | PASSWORD_INVALID |
| USER_INVALID| PASSWORD_INVALID |
| USER_NULL   | PASSWORD       |
| USER_NAME   | PASSWORD_NULL  |
| USER_NULL   | PASSWORD_NULL  |
