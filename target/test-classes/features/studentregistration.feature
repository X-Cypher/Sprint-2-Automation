Feature: Student Registration Functionality

	Background:
		Given user is on the student registration page

	Scenario: Test 1 - Register first student from Excel data
	    When user fills registration form from row 1
	    And user clicks the Add Student button
	    Then student should be registered successfully

	Scenario: Test 2 - Register second student from Excel data
	    When user fills registration form from row 2
	    And user clicks the Add Student button
	    Then student should not be registered and "Please upload your photo" error is shown
	
	Scenario: Test 3 - Register third student from Excel data  
	    When user fills registration form from row 3
	    And user clicks the Add Student button
	    Then student should not be registered and "Your phone number is required" error is shown
	    