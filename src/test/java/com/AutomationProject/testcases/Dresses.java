package com.AutomationProject.testcases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.AutomationProject.pages.DressesSeachPage;
import com.AutomationProject.pages.ProductDetailsPage_Blouse;
import com.AutomationProject.pages.SigninPage;


public class Dresses extends BaseClass{
	@Test
	public void Dreessing() {
		driver.get(Url);
		SigninPage sign = new SigninPage(driver);
		//validation for page
		String expected="Sign in";//it comes from application
		String actual=driver.findElement(By.xpath("//a[@class='login']")).getText();//it comes from selenium
		Assert.assertEquals(actual, expected);
		//sign.getSearch(DRESS);
		sign.getSearch_Button();
		DressesSeachPage dress = new DressesSeachPage(driver);
		String expected2="DRESS";//it comes from application
		String actual1=driver.findElement(By.xpath("//h1[@class='page-heading  product-listing']/span[1]")).getText();//it comes from selenium
		Assert.assertEquals(actual1, expected2);
		dress.getProuct_Blouse();
		ProductDetailsPage_Blouse product = new ProductDetailsPage_Blouse(driver);
		String expected3="Printed Dress";//it comes from application
		String actual2=driver.findElement(By.xpath("//h1[@itemprop='name']")).getText();//it comes from selenium
		product.getSize_Dropdown();
		product.getColour_White();
		product.getPinterest();
	}
}
