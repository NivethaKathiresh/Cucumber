$(document).ready(function() {var formatter = new CucumberHTML.DOMFormatter($('.cucumber-report'));formatter.uri("src/main/resources/linkdlnSignin.feature");
formatter.feature({
  "name": "To validate login functionality in linkedln application",
  "description": "",
  "keyword": "Feature",
  "tags": [
    {
      "name": "@Feature2"
    }
  ]
});
formatter.scenario({
  "name": "",
  "description": "To validate login with valid username and valid password",
  "keyword": "Scenario",
  "tags": [
    {
      "name": "@Feature2"
    }
  ]
});
formatter.before({
  "status": "passed"
});
formatter.step({
  "name": "To launch the url of the test application",
  "keyword": "When "
});
formatter.match({
  "location": "linkedlnSignin.to_launch_the_url_of_the_test_application()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To click the signin button",
  "keyword": "And "
});
formatter.match({
  "location": "linkedlnSignin.to_click_the_signin_button()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To pass the data in email field",
  "keyword": "And "
});
formatter.match({
  "location": "linkedlnSignin.to_pass_the_data_in_email_field()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To pass the data in password field",
  "keyword": "And "
});
formatter.match({
  "location": "linkedlnSignin.to_pass_the_data_in_password_field()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To click on the login button",
  "keyword": "And "
});
formatter.match({
  "location": "linkedlnSignin.to_click_on_the_login_button()"
});
formatter.result({
  "status": "passed"
});
formatter.after({
  "status": "passed"
});
formatter.scenarioOutline({
  "name": "",
  "description": "To validate the positive and negative combination of login functionality",
  "keyword": "Scenario Outline"
});
formatter.step({
  "name": "To launch the url of the test application",
  "keyword": "When "
});
formatter.step({
  "name": "To click on the signin button",
  "keyword": "And "
});
formatter.step({
  "name": "To pass the data \"\u003cemaildatas\u003e\" in email field",
  "keyword": "And "
});
formatter.step({
  "name": "To pass the data \"\u003cpassworddatas\u003e\" in password field",
  "keyword": "And "
});
formatter.step({
  "name": "To click on the login button",
  "keyword": "And "
});
formatter.examples({
  "name": "",
  "description": "",
  "keyword": "Examples",
  "rows": [
    {
      "cells": [
        "emaildatas",
        "passworddatas"
      ]
    },
    {
      "cells": [
        "nive@gmail.com",
        "123456"
      ]
    },
    {
      "cells": [
        "nithu@gmail.com",
        "0456c8"
      ]
    },
    {
      "cells": [
        "jaishu@gmail.com",
        "123rt6"
      ]
    },
    {
      "cells": [
        "student",
        "nive123"
      ]
    }
  ]
});
formatter.scenario({
  "name": "",
  "description": "To validate the positive and negative combination of login functionality",
  "keyword": "Scenario Outline",
  "tags": [
    {
      "name": "@Feature2"
    }
  ]
});
formatter.before({
  "status": "passed"
});
formatter.step({
  "name": "To launch the url of the test application",
  "keyword": "When "
});
formatter.match({
  "location": "linkedlnSignin.to_launch_the_url_of_the_test_application()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To click on the signin button",
  "keyword": "And "
});
formatter.match({
  "location": "linkedlnSignin.to_click_on_the_signin_button()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To pass the data \"nive@gmail.com\" in email field",
  "keyword": "And "
});
formatter.match({
  "location": "linkedlnSignin.to_pass_the_data_in_email_field(String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To pass the data \"123456\" in password field",
  "keyword": "And "
});
formatter.match({
  "location": "linkedlnSignin.to_pass_the_data_in_password_field(String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To click on the login button",
  "keyword": "And "
});
formatter.match({
  "location": "linkedlnSignin.to_click_on_the_login_button()"
});
formatter.result({
  "status": "passed"
});
formatter.after({
  "status": "passed"
});
formatter.scenario({
  "name": "",
  "description": "To validate the positive and negative combination of login functionality",
  "keyword": "Scenario Outline",
  "tags": [
    {
      "name": "@Feature2"
    }
  ]
});
formatter.before({
  "status": "passed"
});
formatter.step({
  "name": "To launch the url of the test application",
  "keyword": "When "
});
formatter.match({
  "location": "linkedlnSignin.to_launch_the_url_of_the_test_application()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To click on the signin button",
  "keyword": "And "
});
formatter.match({
  "location": "linkedlnSignin.to_click_on_the_signin_button()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To pass the data \"nithu@gmail.com\" in email field",
  "keyword": "And "
});
formatter.match({
  "location": "linkedlnSignin.to_pass_the_data_in_email_field(String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To pass the data \"0456c8\" in password field",
  "keyword": "And "
});
formatter.match({
  "location": "linkedlnSignin.to_pass_the_data_in_password_field(String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To click on the login button",
  "keyword": "And "
});
formatter.match({
  "location": "linkedlnSignin.to_click_on_the_login_button()"
});
formatter.result({
  "status": "passed"
});
formatter.after({
  "status": "passed"
});
formatter.scenario({
  "name": "",
  "description": "To validate the positive and negative combination of login functionality",
  "keyword": "Scenario Outline",
  "tags": [
    {
      "name": "@Feature2"
    }
  ]
});
formatter.before({
  "status": "passed"
});
formatter.step({
  "name": "To launch the url of the test application",
  "keyword": "When "
});
formatter.match({
  "location": "linkedlnSignin.to_launch_the_url_of_the_test_application()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To click on the signin button",
  "keyword": "And "
});
formatter.match({
  "location": "linkedlnSignin.to_click_on_the_signin_button()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To pass the data \"jaishu@gmail.com\" in email field",
  "keyword": "And "
});
formatter.match({
  "location": "linkedlnSignin.to_pass_the_data_in_email_field(String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To pass the data \"123rt6\" in password field",
  "keyword": "And "
});
formatter.match({
  "location": "linkedlnSignin.to_pass_the_data_in_password_field(String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To click on the login button",
  "keyword": "And "
});
formatter.match({
  "location": "linkedlnSignin.to_click_on_the_login_button()"
});
formatter.result({
  "status": "passed"
});
formatter.after({
  "status": "passed"
});
formatter.scenario({
  "name": "",
  "description": "To validate the positive and negative combination of login functionality",
  "keyword": "Scenario Outline",
  "tags": [
    {
      "name": "@Feature2"
    }
  ]
});
formatter.before({
  "status": "passed"
});
formatter.step({
  "name": "To launch the url of the test application",
  "keyword": "When "
});
formatter.match({
  "location": "linkedlnSignin.to_launch_the_url_of_the_test_application()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To click on the signin button",
  "keyword": "And "
});
formatter.match({
  "location": "linkedlnSignin.to_click_on_the_signin_button()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To pass the data \"student\" in email field",
  "keyword": "And "
});
formatter.match({
  "location": "linkedlnSignin.to_pass_the_data_in_email_field(String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To pass the data \"nive123\" in password field",
  "keyword": "And "
});
formatter.match({
  "location": "linkedlnSignin.to_pass_the_data_in_password_field(String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To click on the login button",
  "keyword": "And "
});
formatter.match({
  "location": "linkedlnSignin.to_click_on_the_login_button()"
});
formatter.result({
  "status": "passed"
});
formatter.after({
  "status": "passed"
});
});