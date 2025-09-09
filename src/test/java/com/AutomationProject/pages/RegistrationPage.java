package com.AutomationProject.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegistrationPage {
	public WebDriver driver;

	// initialization
	public RegistrationPage(WebDriver rdriver) {
		driver = rdriver;
		PageFactory.initElements(rdriver, this);
	}

	// Utilization
	@FindBy(name = "id_gender")
	WebElement Radio_Button;
	@FindBy(xpath = "(//input[@type='text'])[1]")
	WebElement First_name_TextField;

	@FindBy(css = "input#customer_lastname")
	WebElement Last_name_TextField;
	@FindBy(css = "input#email")
	WebElement Email_TextField;
	@FindBy(xpath = "//input[@type='password']")
	WebElement Password_TextField;
	@FindBy(css = "select#days")
	WebElement Days_Dropdown;
	@FindBy(css = "select#months")
	WebElement Months_Dropdown;
	@FindBy(xpath = "//select[@name='years']")
	WebElement Years_Dropdown;
	@FindBy(xpath = "//input[@id='newsletter']")
	WebElement CheckBox;
	@FindBy(xpath = "//span[text()='Register']")
	WebElement Register;

	public WebElement getPassword_TextField() {
		return Password_TextField;
	}// Utilization

	public void getRegister() {
		Register.click();
	}

	public void getRadio_Button() {
		Radio_Button.click();
	}

	public void getFirst_name_TextField(String abcd) {
		First_name_TextField.sendKeys(abcd);
	}

	public void getLast_name_TextField(String Daverashetty) {
		Last_name_TextField.sendKeys(Daverashetty);
	}

	public void getEmail_TextField(String ramyadaverashetty24) {
		Email_TextField.sendKeys(ramyadaverashetty24);
	}

	public void getPassword_TextField(String AADITRI) {
		Password_TextField.sendKeys(AADITRI);
	}

	public WebElement getDays_Dropdown(int date) {
		return Days_Dropdown;
	}

	public WebElement getMonths_Dropdown() {
		return Months_Dropdown;
	}

	public WebElement getYears_Dropdown() {
		return Years_Dropdown;
	}

	public void getCheckBox() {
		CheckBox.click();
	}
}
