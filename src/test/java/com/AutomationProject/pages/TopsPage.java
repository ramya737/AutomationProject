package com.AutomationProject.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TopsPage {
	public WebDriver driver;

	// initialization
	public TopsPage(WebDriver rdriver) {
		driver = rdriver;
		PageFactory.initElements(rdriver, this);
	}

	// Declaration
	@FindBy(xpath = "//span[@class='category-name']")
	WebElement Header;

	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[2]/div[1]/div[3]/div[1]/div[1]/div[1]/ul[1]/li[1]/a[1]")
	WebElement Tshirts;

	@FindBy(xpath = "//a[normalize-space()='Blouse']")
	WebElement product;
	@FindBy(id="layered_id_attribute_group_1")
	WebElement Size_s;
	public void getSize_s() {
		Size_s.click();
	}

	public String getHeader() {
		return Header.getText();
	}

	public void getTshirts() {
		Tshirts.click();

	}

	public void getProduct() {
		product.click();
	}

}
