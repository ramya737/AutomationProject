package com.AutomationProject.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DRESSESPages {
	public WebDriver driver;

	// initialization
	public DRESSESPages(WebDriver rdriver) {
		driver = rdriver;
		PageFactory.initElements(rdriver, this);
	}
	// declaration

	@FindBy(linkText = "Casual Dresses")
	WebElement Casual_Dress;

	public void getCasual_Dress() {
		Casual_Dress.click();
	}

	@FindBy(linkText = "Evening Dresses")
	WebElement Evening_Dresses;

	public void getEvening_Dresses() {
		Evening_Dresses.click();
	}
}
