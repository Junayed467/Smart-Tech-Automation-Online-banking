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
And Close browser
Examples:
	|Account Number |Account Type|Balance|
	|1234567890|Sarower Ahmmed (Personal)| $10,000.00|
	|0987654321|SmartTech Bussiness Acount|$3500.00|
@Negative @TC_No
Scenario Outline: As a user of smartech Online banking, validate account table

Then Table display or not
And Validate test data not match with "<Account Number>","<Account Type>","<Balance>"
And Close browser
Examples:
	|Account Number |Account Type|Balance|
	|12345890|Adam  (Personal)| $13,000.00|
	|09874321|Jhon Bussiness Acount|$6000.00|

#Detail staement
@Positive @TC_No
Scenario Outline:As a user of smartech Online banking, validate Detail statements

Then Detail staement display or not
And Validate data match with "<Income>","<Expenses>"
And Close browser
Examples:
|Income|Expenses|
|2000|330|

@Negative @TC_No
Scenario Outline:As a user of smartech Online banking, validate Detail statements

Then Detail staement display or not
And Validate data not match with "<Income>","<Expenses>"
And Close browser
Examples:
|Income|Expenses|
|4000|930|

#Monthly Statements:
@Positive @TC_No
Scenario Outline: As a user of SmartTech Online Banking, validate Monthly Statements

Then Monthly statement display or not
And Validate test data match with "<Month>", "<Year>", "<Value>"
And Close browser
Examples:
|Month	|Year	|Value	|
|June	|2023	|2000	|
|May	|2023	|1500	|
|April	|2023	|1000	|

@Negative @TC_No
Scenario Outline: As a user of SmartTech Online Banking, validate Monthly Statement

Then Monthly statement display or not
And Validate test data does not match with "<Month>", "<Year>", "<Value>"
And Close browser
Examples:
|Month	|Year	|Value	|
|May	|2021	|10000	|
|June	|1999	|100	|
|August	|2051	|12000	|

#Yearly Statements:
@Positive @TC_No
Scenario Outline: As a user of SmartTech Online Banking, validate Yearly Statement

Then Yearly statement display or not
And Validate test data match with "<Year>", "<Amount>"
And Close browser
Examples:
|Year	|Amount	|
|2023	|2000	|
|2022	|1000	|
|2021	|500	|

@Negative @TC_No
Scenario Outline: As a user of SmartTech Online Banking, validate Yearly Statement

Then Yearly statement display or not
And Validate test data does not match with "<Year>", "<Amount>"
And Close browser
Examples:
|Year	|Amount	|
|1999	|5000	|
|2081	|7000	|
|2000	|300	|



