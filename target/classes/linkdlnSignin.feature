@Feature2
Feature: To validate login functionality in linkedln application

Scenario:
To validate login with valid username and valid password
When To launch the url of the test application
And To click the signin button
And To pass the data in email field
And To pass the data in password field
And To click on the login button

Scenario Outline:
To validate the positive and negative combination of login functionality
When To launch the url of the test application
And To click on the signin button
And To pass the data "<emaildatas>" in email field
And To pass the data "<passworddatas>" in password field
And To click on the login button

Examples:
| emaildatas          | passworddatas |
| nive@gmail.com      | 123456        |
| nithu@gmail.com     | 0456c8        |
| jaishu@gmail.com    | 123rt6        |
| student             | nive123       |