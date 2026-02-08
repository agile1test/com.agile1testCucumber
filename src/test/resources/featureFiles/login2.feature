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
	|twoValid@gmail.com|
	|threeVal@gmail.com|
	|secondValid@gmail.com|

@invalid @regression
Scenario: Login with invalid email and Password

When user inserts invalid email
And user insert password
And user clicks on Login button
Then user should be navigated to the dashboard 




