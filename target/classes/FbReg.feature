@Feature1
Feature: To validate the account creation of facebook applicatio


Scenario: To create an account
Given To launch the browser and maximize the window
When To launch the url of facebook application
And To click the create new account button
#one dimensional list
And To pass firstname in firstname textbox
|Nivetha|Nithra|Jaishvi|
#one dimensional map
And To pass secondname in secondname textbox
#Key      #value
|Surname1|Kathiresh|
|Surname2|Gunasekaran|
|Surname3|Kathir|
#two dimensional list
And to pass mobileno or email in email textbox
|7550383740|nive@gmail.com|985476123|nithu@gmail.com|
|7658491230|jaishu@gmail.com|mithu@gmail.com|9550543802|

#two dimensional map
And To create password in password textbox
|password1|password2|
|123bhf|1246gh|
|123ert|176bgt|
Then To close the chrome browser
