package com.AutomationProject.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PrintedShiffonDress {
	public WebDriver driver;

	public PrintedShiffonDress(WebDriver rdriver) {
		driver = rdriver;
		PageFactory.initElements(rdriver, this);
	}

	// declaration
	@FindBy(xpath = "//h1[contains(text(),'Printed Chiffon Dress')]")
	WebElement header;
	@FindBy(xpath = "icon-google-plus")
	WebElement Google;

	public void getGoogle() {
		Google.click();
	}

	public String getHeader() {
		return header.getText();
	}
}
