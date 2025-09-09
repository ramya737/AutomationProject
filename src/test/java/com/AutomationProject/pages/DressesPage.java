package com.AutomationProject.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DressesPage {
	public WebDriver driver;

	// initialization
	public DressesPage(WebDriver rdriver) {
		driver = rdriver;
		PageFactory.initElements(rdriver, this);
	}
	// Declaration

	@FindBy(linkText = "Casual Dresses")
	WebElement Casual_Dresses;

	public void getCasual_Dresses() {
		Casual_Dresses.click();
	}

}
