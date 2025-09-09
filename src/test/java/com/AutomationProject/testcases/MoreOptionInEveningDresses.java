package com.AutomationProject.testcases;

import org.testng.annotations.Test;

import com.AutomationProject.pages.DRESSESPages;
import com.AutomationProject.pages.Dreeses_Catalog_Page;
import com.AutomationProject.pages.PrintedDressPage;
import com.AutomationProject.pages.SigninPage;
import com.AutomationProject.pages.WomenPage;

public class MoreOptionInEveningDresses extends BaseClass{
	@Test
	public void Dresses() {
		driver.get(Url);
		SigninPage sign = new SigninPage(driver);
		sign.getWomen();
		WomenPage women = new WomenPage(driver);
		women.getDresses();
		// DressesPage dress=new DressesPage(driver);
		DRESSESPages dresses = new DRESSESPages(driver);
		dresses.getEvening_Dresses();
		Dreeses_Catalog_Page catalog = new Dreeses_Catalog_Page(driver);
		catalog.getCheckBox_S();
		catalog.getColour_Checkbox_pink();
		catalog.getShort_Dress_ChechBox();
		catalog.getPrinted_Dress();
		PrintedDressPage print = new PrintedDressPage(driver);
		print.getTweet();
		print.getSize_Dropdown();
		// print.getColour_Pink();
		print.getSend_To_Friend();
		print.getName_Of_Your_Friend_TextField();
		print.getEmail_Address_Of_YourFriend();
		// print.getPrint();
		driver.quit();
	}
}

