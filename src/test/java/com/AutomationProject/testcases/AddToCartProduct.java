package com.AutomationProject.testcases;

import com.AutomationProject.pages.SigninPage;
import com.AutomationProject.pages.TopsPage;
import com.AutomationProject.pages.TshirtCatalog;
import com.AutomationProject.pages.WomenPage;

public class AddToCartProduct extends BaseClass {
	public void addToCart() {
		driver.get(Url);
		SigninPage sign=new SigninPage(driver);
		sign.getWomen();
		WomenPage women=new WomenPage(driver);
		women.getTops();
		TopsPage tops=new TopsPage(driver);
		tops.getTshirts();
		TshirtCatalog tshirt=new TshirtCatalog(driver);
		tshirt.getSize_CheckBox_L();
		tshirt.getColour_checkBox_Orange();
		tshirt.getCompositions_Cotton();
		tshirt.getProduct();
		//PrintedSummerDressPage print=new PrintedSummerDressPage(driver);
		//WebElement element=driver.findElement(By.xpath="//select[@id='group_1'])/option[2]");
		//Select s=new Select(element);
		driver.quit();
		
}

}


