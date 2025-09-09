package com.AutomationProject.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FaceBook {
	public WebDriver driver;

	public FaceBook(WebDriver rdriver) {
		driver = rdriver;
		PageFactory.initElements(rdriver, this);
	}

	// declaration
	@FindBy(css = "div._8ice")
	WebElement header;
	@FindBy(id = "email")
	WebElement emailTextField;

	@FindBy(id = "pass")
	WebElement passwordTextField;
	@FindBy(name = "login")
	WebElement password;

	public String getHeader() {
		return header.getText();
	}

	public void getEmailTextField(String Ramya) {
		emailTextField.sendKeys(Ramya);
	}

	public void getPasswordTextField(String Aaaaaa) {
		passwordTextField.sendKeys(Aaaaaa);
	}

	public void getPassword() {
		password.click();
	}
}
