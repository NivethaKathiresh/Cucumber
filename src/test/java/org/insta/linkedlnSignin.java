package org.insta;

import org.pojo.LinkedlnPojo;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class linkedlnSignin extends BaseClass {
	
	LinkedlnPojo l;
	
	@When("To launch the url of the test application")
	public void to_launch_the_url_of_the_test_application() {
		launchUrl("https://in.linkedin.com/");
	}

	@When("To click the signin button")
	public void to_click_the_signin_button() {
	    l=new LinkedlnPojo();
	    clickButton(l.getSignin());
	}

	@When("To pass the data in email field")
	public void to_pass_the_data_in_email_field() {
		 l=new LinkedlnPojo(); 
		 passText("nive1@gmail.com", l.getUserName());
	}

	@When("To pass the data in password field")
	public void to_pass_the_data_in_password_field() {
		 l=new LinkedlnPojo();
		 passText("123456", l.getPassword());
	}

	@When("To click on the login button")
	public void to_click_on_the_login_button() {
		 l=new LinkedlnPojo();
		 clickButton(l.getSubmit());
	}

	@When("To click on the signin button")
	public void to_click_on_the_signin_button() {
		l=new LinkedlnPojo();
	    clickButton(l.getSignin());
	}

	@When("To pass the data {string} in email field")
	public void to_pass_the_data_in_email_field(String em) {
		l=new LinkedlnPojo(); 
		 passText(em, l.getUserName());
	}

	@When("To pass the data {string} in password field")
	public void to_pass_the_data_in_password_field(String pass) {
		 l=new LinkedlnPojo();
		 passText(pass, l.getPassword());
	}



}
