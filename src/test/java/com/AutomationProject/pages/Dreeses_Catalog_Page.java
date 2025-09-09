package com.AutomationProject.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Dreeses_Catalog_Page {
	public WebDriver driver;

	// initialization
	public Dreeses_Catalog_Page(WebDriver rdriver) {
		driver = rdriver;
		PageFactory.initElements(rdriver, this);
	}

	// Declaration
	@FindBy(xpath = "(//input[@class='checkbox'])[1]")
	WebElement CheckBox_S;

	@FindBy(css = "select#selectProductSort")
	WebElement Sortby_Dropdown;
	@FindBy(css = "input#layered_id_attribute_group_24")
	WebElement Colour_Checkbox_pink;
	@FindBy(css = "input#layered_id_feature_19")
	WebElement Short_Dress_ChechBox;
	@FindBy(xpath = "(//a[@class='product-name'])[1]")
	WebElement Printed_Dress;

	// Utilization
	public void getPrinted_Dress() {
		Printed_Dress.click();
	}

	public void getShort_Dress_ChechBox() {
		Short_Dress_ChechBox.click();
	}

	public void getColour_Checkbox_pink() {
		Colour_Checkbox_pink.click();
	}

	public void getCheckBox_S() {
		CheckBox_S.click();
	}

	public void getSortby_Dropdown(String Lowest_first) {
		Sortby_Dropdown.sendKeys(Lowest_first);
	}
}
