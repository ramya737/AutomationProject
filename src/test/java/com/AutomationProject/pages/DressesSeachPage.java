package com.AutomationProject.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DressesSeachPage {

	public WebDriver driver;

	// initialization
	public DressesSeachPage(WebDriver rdriver) {
		driver = rdriver;
		PageFactory.initElements(rdriver, this);
	}
	// Declaration

	@FindBy(xpath = "(//a[@class='product-name'])[1]")
	WebElement Prouct_Blouse;

	public void getProuct_Blouse() {
		Prouct_Blouse.click();
	}
}
