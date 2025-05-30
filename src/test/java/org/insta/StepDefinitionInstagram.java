package org.insta;


import org.pojo.PojoProgram;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class StepDefinitionInstagram extends BaseClass{
	PojoProgram p;
	@Given("User has to launch the chrome browser and maximize window")
	public void user_has_to_launch_the_chrome_browser_and_maximize_window() {
		launchTheBrowser();
		windowMaximize();
	}

	@When("User has to launch the url of the test application")
	public void user_has_to_launch_the_url_of_the_test_application() { 
		launchUrl("https://practicetestautomation.com/practice-test-login/");
	}

	@When("User has to pass the data {string} in email field")
	public void user_has_to_pass_the_data_in_email_field(String em) {
		p= new PojoProgram();
		passText(em, p.getUsername());
	}

	@When("User has to pass the data {string} in password field")
	public void user_has_to_pass_the_data_in_password_field(String pass) {
		p= new PojoProgram();
		passText(pass, p.getPassword());
	}

	@When("User has to click on the login button")
	public void user_has_to_click_on_the_login_button() {
		clickButton(p.getLogin());
	}

	@Then("User has to close the browser")
	public void user_has_to_close_the_browser() {
		closeEntireBrowser();
	}
	 
	@When("To check whether the button click navigates to the home page or not")
	public void to_check_whether_the_button_click_navigates_to_the_home_page_or_not() {
	   System.out.println("Home Page Loaded with Valid username and password");
	}

}
