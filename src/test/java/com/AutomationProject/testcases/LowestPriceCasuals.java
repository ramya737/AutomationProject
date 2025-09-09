package com.AutomationProject.testcases;

import org.testng.annotations.Test;

import com.AutomationProject.pages.DRESSESPages;
import com.AutomationProject.pages.Dreeses_Catalog_Page;
import com.AutomationProject.pages.SigninPage;

public class LowestPriceCasuals extends BaseClass{
	@Test
	public void Options() {
		driver.get(Url);
		SigninPage sign = new SigninPage(driver);
		sign.getDRESSES();
		 DRESSESPages dress=new DRESSESPages(driver);
		dress.getCasual_Dress();
		Dreeses_Catalog_Page catalog = new Dreeses_Catalog_Page(driver);
		catalog.getCheckBox_S();
		catalog.getSortby_Dropdown("Lowest_first");
		driver.quit();
}
}