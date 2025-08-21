Feature: State Pass Application

  Scenario Outline: When the user enters valid travel details for state pass <Index>
    Given the user is on the State Pass page
    When the user enters "<Name>", "<State>", "<Gender>", "<Email>", "<Mobile1>", "<Mobile2>", "<Mobile3>", "<Aadhaar>", "<Reason>", "<TravelBy>", "<AnythingToSay>","<Date>"
    And the user clicks the Submit button
    Then the user should see the submitted details in the confirmation view

    Examples:
   | Index | Name   | State        | Gender  | Email           | Mobile1 | Mobile2 | Mobile3 | Aadhaar      | Reason       | TravelBy | AnythingToSay              | Date      |
   |  1    | Shikhar| Maharashtra  | Male    | shikhar@mail.com| 789     | 012     | 3456    | 123456789012 | Wedding      | Bus      | Need pass urgently         | 26/04/2021|
   |  2    | Anuraj | Goa          | Male    | anuraj@mail.com | 998     | 877     | 6655    | 234567890123 | Vaccination  | Train    |                            | 12/02/2022|
   |  3    | Sam    | Kerala       | Male    | Sam@mail.com    | 887     | 766     | 5544    | 345678901234 | Interview    | Car      | Job interview letter       | 01/11/2020|
   |  4    | John   | Gujarat      | Female  | john@mail.com   | 776     | 655     | 4433    | 456789012345 | Funeral      | Bus      |                            | 22/06/2021|
   |  5    | Rahul  | Delhi        | Male    | rahul@mail.com  | 766     | 544     | 3322    | 567890123456 | Exams        | Train    | Final semester exams       | 05/11/2022|
   |  6    | Prakhar| Punjab       | Female  | prakhar@mail.com| 912     | 345     | 6789    | 678901234567 | Wedding      | Car      | Wedding is tomorrow        | 12/09/2023|
   

  Scenario: When the user submits without any input
    Given the user is on the State Pass page
    When the user clicks the Submit button without filling the form
    Then the user should see a validation message
    
    Scenario: When the user submits with invalid Email
    Given the user is on the State Pass page
    When the user enters "shikhar", "Goa", "Male", "727", "119", "3642", "131424546316", "Exams", "Car", "", "24/08/2022"
    And the user enters Invalid Email from Excel File
    And the user clicks the Submit button
   Then the user should see an email validation error

    Scenario Outline: Submit form with invalid mobile number length <Index>
    Given the user is on the State Pass page
    When the user enters "<Name>", "<State>", "<Gender>", "<Email>", "<Mobile1>", "<Mobile2>", "<Mobile3>", "<Aadhaar>", "<Reason>", "<TravelBy>", "<AnythingToSay>","<Date>"
    And the user clicks the Submit button
    Then the user should see a mobile number validation error

    Examples:
   | Index | Name   | State        | Gender  | Email           | Mobile1 | Mobile2 | Mobile3 | Aadhaar      | Reason       | TravelBy | AnythingToSay              | Date      |
   |  1    | Shikhar| Maharashtra  | Male    | shikhar@mail.com| 789     | 012     | 345     | 123456789012 | Wedding      | Bus      | Need pass urgently         | 26/04/2021|
   |  2    | Anuraj | Goa          | Male    | anuraj@mail.com | 998     | 67      | 665     | 234567890123 | Vaccination  | Train    |                            | 12/02/2022|
   |  3    | Sam    | Kerala       | Male    | Sam@mail.com    | 887     | 76      | 554     | 345678901234 | Interview    | Car      | Job interview letter       | 01/11/2020|
   |  4    | Rahul  | Gujarat      | Female  | rahul@mail.com  |  76     | 655     | 4433    | 456789012345 | Funeral      | Bus      |                            | 22/06/2021|
   |  5    | John   | Delhi        | Male    | john@mail.com   | 766     | 544     | 332     | 567890123456 | Exams        | Train    | Final semester exams       | 05/11/2022|