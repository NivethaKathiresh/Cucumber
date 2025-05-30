package org.insta;

import org.pojo.FbPojo;
import org.pojo.LinkedlnPojo;

import cucumber.api.java.en.When;

public class FbloginSteoDefinition extends BaseClass {
	FbPojo l;
	@When("User To launch the url of the test application")
	public void user_To_launch_the_url_of_the_test_application() {
		launchUrl("https://www.facebook.com/");
	}

	@When("User To pass the data in email field")
	public void user_To_pass_the_data_in_email_field() {
		 l=new FbPojo(); 
		 passText("nive1@gmail.com", l.getEmail());
	}

	@When("User To pass the data in password field")
	public void user_To_pass_the_data_in_password_field() {
		 l=new FbPojo(); 
		 passText("12345", l.getPassword());
	}

	@When("User To click on the login button")
	public void user_To_click_on_the_login_button() {
		l=new FbPojo();
	    clickButton(l.getLogin());
	}

	@When("User To pass the data {string} in email field")
	public void user_To_pass_the_data_in_email_field(String em) {
		l=new FbPojo();
		passText(em, l.getEmail());
	}

	@When("User To pass the data {string} in password field")
	public void user_To_pass_the_data_in_password_field(String pass) {
		l=new FbPojo();
		passText(pass, l.getPassword());
	}



}
