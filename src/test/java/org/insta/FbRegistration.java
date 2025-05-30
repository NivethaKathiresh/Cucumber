
package org.insta;

import java.util.List;
import java.util.Map;

import org.pojo.FbPojoSignup;
import io.cucumber.datatable.*;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class FbRegistration extends BaseClass{
	FbPojoSignup f;
	@Given("To launch the browser and maximize the window")
	public void to_launch_the_browser_and_maximize_the_window() {
		launchTheBrowser();
		windowMaximize();
	}

	@When("To launch the url of facebook application")
	public void to_launch_the_url_of_facebook_application() {
		launchUrl("https://en-gb.facebook.com/");
	}

	@When("To click the create new account button")
	public void to_click_the_create_new_account_button() {
		f=new FbPojoSignup();
		clickButton(f.getAccount());
	}

	@When("To pass firstname in firstname textbox")
	public void to_pass_firstname_in_firstname_textbox(DataTable d) throws InterruptedException {
		Thread.sleep(3000);
		List<String> l = d.asList();
		f=new FbPojoSignup();
		passText(l.get(2), f.getFirstname());
	   
	}

	@When("To pass secondname in secondname textbox")
	public void to_pass_secondname_in_secondname_textbox(DataTable d) {
		f=new FbPojoSignup();
		Map<String, String> m = d.asMap(String.class, String.class);
		passText(m.get("Surname3"), f.getSurname());
	}

	@When("to pass mobileno or email in email textbox")
	public void to_pass_mobileno_or_email_in_email_textbox(DataTable d) {
		List<List<String>> ls = d.asLists();
		f=new FbPojoSignup();
		passText(ls.get(0).get(2), f.getEmail());
	}

	@When("To create password in password textbox")
	public void to_create_password_in_password_textbox(DataTable d) {
		List<Map<String, String>> ms = d.asMaps(String.class, String.class);
		f=new FbPojoSignup();
	    passText(ms.get(0).get("password2"), f.getPassword());
	}

	@Then("To close the chrome browser")
	public void to_close_the_chrome_browser() {
		//closeEntireBrowser();
	}


}
