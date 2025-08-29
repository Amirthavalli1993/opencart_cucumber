Feature: Login 
As a user, I want to successfully navigated to login page

	Scenario: Login with valid credentials
		Given the user is on login page
		When User enters valid username "balasmb@gmail.com" and password "Sanathba@07"
		And the user clicks login button
		Then the user should be redirected to My Account page
		