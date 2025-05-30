package org.pojo;

import org.insta.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LinkedlnPojo extends BaseClass{
public LinkedlnPojo() {
	PageFactory.initElements(driver, this);
}

@FindBy(xpath="//a[@class='nav__button-secondary btn-secondary-emphasis btn-md']")
private WebElement signin;

@FindBy(id="username")
private WebElement userName;

@FindBy(xpath="//input[@type=\"password\"]")
private WebElement password;

@FindBy(xpath="//button[@aria-label=\"Sign in\"]")
private WebElement submit;

public WebElement getSignin() {
	return signin;
}

public WebElement getUserName() {
	return userName;
}

public WebElement getPassword() {
	return password;
}

public WebElement getSubmit() {
	return submit;
}



}
