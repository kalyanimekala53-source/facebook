Feature: login feature of Face book page
 We need validate the login feature test scenarios
 
 @SIT
 Scenario: Validate the login feature with Valid username and password
 
 Given user is login page 
 When user enters valid username "Testing@gmail.com"
 And user enters valid password "P22332"
 And clicks on submit button
 
 
 @SIT
 Scenario: Validate the login feature with inValid username and password
 
 Given user is login page 
 When user enters valid username "Testing@gmail.com"
 And user enters valid password "P22332"
 And clicks on submit button
 Then user should be able to see the error message
 
 
 @smoke
 Scenario Outline: Validate the login functionality with valid username and password
 Given user is login page
 When user enters valid usernameM "<username>"
 And user enters valid passwordM "<password>"
 And clicks on submit button
 
 
 
 Examples:
|username|password|
|kphb@gmailcom|P3234#$$$|
|selenium@gmailcom|P334sdTet|