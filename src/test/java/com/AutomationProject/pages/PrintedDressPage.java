package com.AutomationProject.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PrintedDressPage {
	public WebDriver driver;

	// initialization
	public PrintedDressPage(WebDriver rdriver) {
		driver = rdriver;
		PageFactory.initElements(rdriver, this);
	}

	// Utilization
	@FindBy(xpath = "(//button[@type='button'])[1]")
	WebElement Tweet;
	@FindBy(xpath = "//select[@id='group_1']/option[text()='M']")
	WebElement Size_Dropdown;
	@FindBy(xpath = "//a[@title='Pink']")
	WebElement Colour_Pink;
	@FindBy(xpath = "//a[@href='#send_friend_form']")
	WebElement Send_To_Friend;
	@FindBy(css = "input#friend_name")
	WebElement Name_Of_Your_Friend_TextField;

	@FindBy(css = "input#friend_email")
	WebElement Email_Address_Of_YourFriend;
	@FindBy(xpath = "//a[@href='javascript:print();']")
	WebElement Print;

	public void getPrint() {
		Print.click();
	}

	public void getName_Of_Your_Friend_TextField() {
		Name_Of_Your_Friend_TextField.click();
	}

	public void getEmail_Address_Of_YourFriend() {
		Email_Address_Of_YourFriend.click();
	}

	public void getSend_To_Friend() {
		Send_To_Friend.click();
	}

	public void getColour_Pink() {
		Colour_Pink.click();
	}

	public void getSize_Dropdown() {
		Size_Dropdown.click();
	}

	public void getTweet() {
		Tweet.click();
	}

}
