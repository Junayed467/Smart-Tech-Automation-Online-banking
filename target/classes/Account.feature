@Function @Smoke @Regression
Feature: Account function test
Background:
Given Open browser
And Go to application
When Need Login with valid credential
And Go to Account page

#Account Table
@Positive @TC_No
Scenario Outline: As a user of smartech Online banking, validate account table

Then Table display or not
And Validate test data match with "<Account Number>","<Account Type>","<Balance>"
Examples:
	|Account Number |Account Type|Balance|
	|1234567890|Sarower Ahmmed (Personal)| $10,000.00|
	|0987654321|SmartTech Bussiness Acount|$3500.00|
@Negative @TC_No
Scenario Outline: As a user of smartech Online banking, validate account table

Then Table display or not
And Validate test data not match with "<Account Number>","<Account Type>","<Balance>"
Examples:
	|Account Number |Account Type|Balance|
	|12345890|Adam  (Personal)| $13,000.00|
	|09874321|Jhon Bussiness Acount|$6000.00|

#Detail staement
@Positive @TC_No
Scenario Outline:As a user of smartech Online banking, validate Detail statements

Then Detail staement display or not
Then Validate data match with "<Income>","<Expenses>"
Examples:
|Income|Expenses|
|2000|330|

@Negative @TC_No
Scenario Outline:As a user of smartech Online banking, validate Detail statements

Then Detail staement display or not
Then Validate data not match with "<Income>","<Expenses>"
Examples:
|Income|Expenses|
|4000|930|

#Monthly Statements:

#Yearly Statements: