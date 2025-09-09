package com.AutomationProject.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TopSellers {
	public WebDriver driver;

	// initialization
	public TopSellers(WebDriver rdriver) {
		driver = rdriver;
		PageFactory.initElements(rdriver, this);
	}

	// declaration
	@FindBy(linkText = "Top sellers")
	WebElement TopSeller;

	@FindBy(id = "color_37")
	WebElement Colour_Green;

	public void getColour_Green() {
		Colour_Green.click();
	}

	public void getTopSeller() {
		TopSeller.click();
	}
}