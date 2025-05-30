package org.insta;

import cucumber.api.java.After;
import cucumber.api.java.Before;

public class HooksClass extends BaseClass{

	@Before
	public void precondition() {
		launchTheBrowser();
		windowMaximize();
	}
	
	@After
	public void postcondition() {
		//closeEntireBrowser();
	}
}
