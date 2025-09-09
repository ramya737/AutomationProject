package com.AutomationProject.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TshirtCatalog {
	public WebDriver driver;

	// initialization
	public TshirtCatalog(WebDriver rdriver) {
		driver = rdriver;
		PageFactory.initElements(rdriver, this);
	}

	// Declaration
	@FindBy(xpath = "//span[@class='category-name']")
	WebElement Header;
	@FindBy(xpath = "(//input[@type='checkbox'])[1]")
	WebElement Verify_L;
	@FindBy(css = "input#layered_id_feature_17")
	WebElement SortSleeve;
	@FindBy(xpath = "(//input[@type='checkbox'])[3]")
	WebElement Size_CheckBox_L;
	@FindBy(css = "input#layered_id_attribute_group_13")
	WebElement Colour_checkBox_Orange;
	@FindBy(xpath = "//input[@type='checkbox'])[5]")
	WebElement Compositions_Cotton;
	@FindBy(xpath = "(//a[@class='product-name'])[1]")
	WebElement Product;
	@FindBy(css = "input#layered_id_attribute_group_14")
	WebElement Check_Box_Blue;
	@FindBy(xpath = "(//button[@type='submit'])[1]")
	WebElement Compare;
	@FindBy(xpath = "(//a[@title='Faded Short Sleeve T-shirts'])[1]")
	WebElement Product_RM;

	@FindBy(xpath = "(//i[@class='icon-chevron-right right'])[3]")
	WebElement AllSpecials_Btn;

	public void getAllSpecials_Btn() {
		AllSpecials_Btn.click();
	}

	public void getProduct_RM() {
		Product_RM.click();
	}

	public void getCompare() {
		Compare.click();
	}

	public void getVerify_L() {
		Verify_L.click();
	}

	public String getHeader() {
		return Header.getText();
	}

	public void getSortSleeve() {
		SortSleeve.click();
	}

	public void getCheck_Box_Blue() {
		Check_Box_Blue.click();
	}

	public void getProduct() {
		Product.click();
	}

	public WebElement getSize_CheckBox_L() {
		return Size_CheckBox_L;
	}

	public WebElement getColour_checkBox_Orange() {
		return Colour_checkBox_Orange;
	}

	public WebElement getCompositions_Cotton() {
		return Compositions_Cotton;
	}
}
