package com.AutomationProject.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WomenPage {
	public WebDriver driver;

	// initialization
	public WomenPage(WebDriver rdriver) {
		driver = rdriver;
		PageFactory.initElements(rdriver, this);
	}

	// Declaration
	@FindBy(xpath = "//span[@class='category-name']")
	WebElement Header;

	public String getHeader() {
		return Header.getText();
	}

	@FindBy(xpath = "(//a[text()='Tops'])[2]")
	WebElement Tops;
	@FindBy(linkText = "Dresses")
	WebElement Dresses;

	public void getDresses() {
		Dresses.click();
	}

	// Utilization
	public void getTops() {
		Tops.click();
	}

}
