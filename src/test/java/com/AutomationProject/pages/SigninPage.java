package com.AutomationProject.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SigninPage {
	public WebDriver driver;

	// initialization
	public SigninPage(WebDriver rdriver) {
		driver = rdriver;
		PageFactory.initElements(rdriver, this);
	}

	// Declaration
	@FindBy(id = "header_logo")
	WebElement header;
	@FindBy(id = "search_query_top")
	WebElement Search;
	@FindBy(xpath = "//a[@class='login']")
	WebElement Signin;
	@FindBy(xpath = "//span[normalize-space()='Create an account']")
	WebElement Create_an_account;
	@FindBy(css = "input#email")
	WebElement Email_aadress_TextField;
	@FindBy(css = "input#passwd")
	WebElement Password;
	@FindBy(linkText = "Forgot your password?")
	WebElement Forgot_Password;
	@FindBy(xpath = "(//a[@class='sf-with-ul'])[4]")
	WebElement DRESSES;
	@FindBy(xpath = "//a[@title='Women']")
	WebElement Women;
	@FindBy(linkText = "Casual Dresses")
	WebElement Casual_Dress;
	@FindBy(xpath = "//button[@name='submit_search']")
	WebElement Search_Button;
	@FindBy(linkText="T-shirts")
	WebElement TSHIRTS;
	public void getTSHIRTS() {
		TSHIRTS.click();
	}

	public String getHeader() {
		return header.getText();
	}

	public void getSearch_Button() {
		Search_Button.click();
	}

	public void getCasual_Dress() {
		Casual_Dress.click();
	}

	public void getWomen() {
		Women.click();
	}

	public WebDriver getDriver() {
		return driver;
	}

	public void getSearch(String Dressess) {
		Search.sendKeys(Dressess);
		Search.click();
	}

	public void getEmail_aadress_TextField(String ramyadevarashetty24) {
		Email_aadress_TextField.sendKeys(ramyadevarashetty24);
	}

	public void getPassword(String AADITRI) {
		Password.sendKeys(AADITRI);
	}

	public void getCreate_an_account() {
		Create_an_account.click();
	}

	public void getForgot_Password() {
		Forgot_Password.click();
	}

	public void getDRESSES() {
		DRESSES.click();
	}

	public void getSignin() {
		Signin.click();

	}

}
