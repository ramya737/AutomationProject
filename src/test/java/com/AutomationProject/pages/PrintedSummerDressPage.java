package com.AutomationProject.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class PrintedSummerDressPage {
	public WebDriver driver;

	// initialization
	public PrintedSummerDressPage(WebDriver rdriver) {
		driver = rdriver;
		PageFactory.initElements(rdriver, this);
	}

	// Utilization
	@FindBy(xpath = "//h1[text()='Printed Summer Dress']")
	WebElement header;

	@FindBy(xpath = "(//select[@id='group_1'])/option[2]")
	WebElement dropdown;
	@FindBy(css = "i.icon-plus")
	WebElement PlusIcon;
	@FindBy(css = "i.icon-facebook")
	WebElement FaceBook;
	@FindBy(css = "input#quantity_wanted")
	WebElement Quantity_TextField;
	@FindBy(id = "color_16")
	WebElement Colour_Blue;
	@FindBy(css = "button[name='Submit'] span")
	WebElement AddToCart;

	public void getAddToCart() {
		AddToCart.click();
	}

	public void getColour_Blue() {
		Colour_Blue.click();
	}

	public void getQuantity_TextField() {
		Quantity_TextField.click();
	}

	public String getHeader() {
		return header.getText();
	}

	public void getFaceBook() {
		FaceBook.click();
	}

	public void getPlusIcon() {
		PlusIcon.click();
	}

	public String getDropdown() {
		return dropdown.getText();
	}

}
