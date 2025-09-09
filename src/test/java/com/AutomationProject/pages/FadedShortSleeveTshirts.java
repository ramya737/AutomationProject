package com.AutomationProject.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FadedShortSleeveTshirts {
	public WebDriver driver;

	public FadedShortSleeveTshirts(WebDriver rdriver) {
		driver = rdriver;
		PageFactory.initElements(rdriver, this);
	}

	// declaration
	@FindBy(xpath = "//h1[text()='Faded Short Sleeve T-shirts']")
	WebElement header;
	@FindBy(css = "i.icon-google-plus")
	WebElement google;
	@FindBy(css = "button#color_13")
	WebElement orange;
	@FindBy(xpath = "//a[@style='background:#5D9CEC;']")
	WebElement blue;
	@FindBy(xpath = "//button[@data-type='twitter']")
	WebElement Twitter;

	public void getTwitter() {
		Twitter.click();
	}

	public void getBlue() {
		blue.click();
	}

	public void getOrange() {
		orange.click();
	}

	public void getGoogle() {
		google.click();
	}

	public String getHeader() {
		return header.getText();
	}

}
