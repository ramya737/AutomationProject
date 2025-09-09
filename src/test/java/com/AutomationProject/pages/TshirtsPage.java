package com.AutomationProject.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TshirtsPage {
	public WebDriver driver;

	// initialization
	public TshirtsPage(WebDriver rdriver) {
		driver = rdriver;
		PageFactory.initElements(rdriver, this);
	}
	// Declaration

	@FindBy(xpath = "//input[@class='checkbox'])[1]")
	WebElement CheckBox_s;
	@FindBy(xpath = "//input[@value='3_1']")
	WebElement Check_Box_L;

	public void getCheck_Box_L() {
		Check_Box_L.click();
	}

	// Uttilization
	public void getCheckBox_s() {
		CheckBox_s.click();
	}

}
