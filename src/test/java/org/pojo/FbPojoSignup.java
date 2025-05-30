package org.pojo;

import java.util.Base64;

import org.insta.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FbPojoSignup extends BaseClass {

	public FbPojoSignup() {
		PageFactory.initElements(driver, this);
}
	@FindBy(xpath="//a[text()=\"Create new account\"]")
	private WebElement account;
	
	@FindBy(name="firstname")
	private WebElement firstname;
	
	@FindBy(xpath="(//input[@type=\"text\"])[2]")
	private WebElement surname;
	
	@FindBy(xpath="(//input[@type=\"text\"])[5]")
	private WebElement email;
	
	@FindBy(xpath="//input[@type=\"password\"]")
	private WebElement password;

	public WebElement getAccount() {
		return account;
	}

	public WebElement getFirstname() {
		return firstname;
	}

	public WebElement getSurname() {
		return surname;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getPassword() {
		return password;
	}
}
