package com.AutomationProject.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductDetailsPage_Blouse {
	public WebDriver driver;

	// initialization
	public ProductDetailsPage_Blouse(WebDriver rdriver) {
		driver = rdriver;
		PageFactory.initElements(rdriver, this);
	}

	// Declaration
	@FindBy(xpath = "//select[@id='group_1']/option[@value='2']")
	WebElement Size_Dropdown;

	@FindBy(xpath = "//a[@title='White']")
	WebElement Colour_White;
	@FindBy(xpath = "//button[@data-type='pinterest']")
	WebElement Pinterest;

	public void getPinterest() {
		Pinterest.click();
	}

	public void getSize_Dropdown() {
		Size_Dropdown.click();
	}

	public void getColour_White() {
		Colour_White.click();
	}
}
