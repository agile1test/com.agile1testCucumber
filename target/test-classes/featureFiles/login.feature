Feature: Login Feature


Background: 
Given User is in the login page
@regression
Scenario Outline: Login with valid username and password

When user inserts valid "<email>"
And user insert password
And user clicks on Login button
Then user should be navigated to the dashboard 


Examples: 
	|email|
	|validOne@gmail.com|
	|validTwo@gmail.com|
	|validThree@gmail.com|
	|validFinal@gmail.com|
@invalid @smoke
Scenario: Login with invalid email and Password

When user inserts invalid email
And user insert password
And user clicks on Login button
Then user should be navigated to the dashboard 




