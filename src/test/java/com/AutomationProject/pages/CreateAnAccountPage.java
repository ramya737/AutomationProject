package com.AutomationProject.pages;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateAnAccountPage {
	public WebDriver driver;
	//initialization
		public  CreateAnAccountPage(WebDriver rdriver) {
			driver = rdriver;
			PageFactory.initElements(rdriver, this);
		}
		//Declaration
		
		@FindBy(css="input#email_create")
		WebElement email_Address_Textfield;
		
		@FindBy(xpath="//i[@class='icon-user left']")
		WebElement Create_an_account_button;
		//Utilization
		 public void getCreate_an_account_button() {
			 Create_an_account_button.click();}
		

		public void getemail_address_Textfield() {
			 email_Address_Textfield.click();
		}
		
}

