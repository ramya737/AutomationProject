package com.AutomationProject.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyAccountPage {
	public WebDriver driver;

	// initialization
	public MyAccountPage(WebDriver rdriver) {
		driver = rdriver;
		PageFactory.initElements(rdriver, this);
	}

	// Declaration
	@FindBy(xpath = "//a[text()='Women']")
	WebElement WOMEN;

	// Initialization
	public void getWOMEN() {
		WOMEN.click();
	}
}
