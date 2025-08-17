Feature: Login functionality for Smart University

  Scenario: Login with case-sensitive username
	  Given user is on the login page
	  When user enters username "admin"
	  And user enters password "admin#123"
	  And user enters correct captcha
	  And user clicks the submit button and accepts alert
	  Then user should be redirected to SmartUniversity home page


  Scenario: Login with invalid username and valid password
      Given user is on the login page
      When user enters username "wrongUser"
      And user enters password "admin#123"
      And user clicks the login button
      Then user should see message "Username is not correct"