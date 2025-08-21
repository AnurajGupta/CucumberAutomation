@virustest
Feature: Virus Test Form Submission

# to run 1 scenario on multiple test data,we use scenario outline
  Scenario Outline: Submit form with all valid inputs <Index>
    Given the user is on the Virus Test page
    When the user fills the form with Age60: "<Age60>", Age10: "<Age10>", Living: "<Living>", Contact: "<Contact>", and Symptoms: "<Symptoms>"
    And clicks on submit
    Then the resultant message should be displayed

    Examples:
  |  Index | Age60 | Age10 | Living | Contact | Symptoms                                        |
  |    1   | Yes   | No    | Alone  | Yes     | Feeling tired or week                           |
  |    2   | No    | Yes   | Family | No      | Persistent cough                                |
  |    3   | Yes   | No    | Alone  | Yes     | Runny nose                                      |
  |    4   | No    | No    | Family | Yes     | Head ache                                       |
  |    5   | Yes   | No    | Alone  | No      | Loss of taste or smell                          |
  |    6   | No    | No    | Family | Yes     | Feeling tired or week,Head ache                 |
  |    7   | Yes   | Yes   | Alone  | No      | Persistent cough,Loss of taste or smell         |
  |    8   | No    | No    | Family | No      |                                                 |

  Scenario: Submit form with no input
    Given the user is on the Virus Test page
    When the user clicks on submit
    Then appropriate validation errors should be displayed
    
#Background: List of steps run before each of the scenarios






# Background: I am givin common steps to run before all scenarios
	# Given I navigate to the login page
	# And I submit correct username and password
	# When I click on the submit button
	
# @LoginHRM
# Scenario: Login Scenario of OrangeHRM
	# Then I am logged in
	
# @LogoutHRM
# Scenario: Logout scenario of OrangeHRM
	# Then I am inside the homepage
	# And I validate the presence of logout link