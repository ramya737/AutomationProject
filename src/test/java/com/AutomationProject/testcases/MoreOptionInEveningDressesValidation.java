package com.AutomationProject.testcases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.AutomationProject.pages.DRESSESPages;
import com.AutomationProject.pages.Dreeses_Catalog_Page;
import com.AutomationProject.pages.PrintedDressPage;
import com.AutomationProject.pages.SigninPage;
import com.AutomationProject.pages.WomenPage;

public class MoreOptionInEveningDressesValidation extends BaseClass{
	@Test
	public void Dresses() {
		driver.get(Url);
		SigninPage sign = new SigninPage(driver);
		String expected = "Sign in";
		System.out.println(expected);
		String  actual= driver.findElement(By.xpath("(//a[@rel='nofollow'])[1]")).getText();
		System.out.println(actual);
		Assert.assertEquals(actual, expected);
		sign.getWomen();
		WomenPage women = new WomenPage(driver);
		String expected1 = "WOMEN";
		System.out.println(expected1);
		String actual1 = driver.findElement(By.xpath("//h2[@class='title_block']")).getText();
		System.out.println(actual1);
		Assert.assertEquals(actual1, expected1);
		women.getDresses();
		// DressesPage dress=new DressesPage(driver);
		DRESSESPages dresses = new DRESSESPages(driver);
		String expected2 = "DRESSES";
		System.out.println(expected2);
		String actual2 = driver.findElement(By.xpath("//h2[@class='title_block']")).getText();
		System.out.println(actual2);
		Assert.assertEquals(actual2, expected2);// static and hard assert and inbuilt class
		dresses.getEvening_Dresses();
		Dreeses_Catalog_Page catalog = new Dreeses_Catalog_Page(driver);
		String expected3 = "EVENING DRESSESThere is 1 product.";
		System.out.println(expected3);
		String actual3 = driver.findElement(By.xpath("//h1[@class='page-heading product-listing']")).getText();
		System.out.println(actual3);
		catalog.getCheckBox_S();
		catalog.getColour_Checkbox_pink();
		catalog.getShort_Dress_ChechBox();
		catalog.getPrinted_Dress();
		PrintedDressPage print = new PrintedDressPage(driver);
		String expected5 = "Printed Chiffon Dress";
		System.out.println(expected5);
		//String actual5 = driver.findElement(By.xpath("//h1[starts-with(text(),'Printed Dress')]")).getText();
		String actual5 = driver.findElement(By.xpath("//h1[starts-with(text(),'Printed')]")).getText();
		System.out.println(actual5);
		Assert.assertEquals(actual5, expected5);
		print.getTweet();
		print.getSize_Dropdown();
		// print.getColour_Pink();
		print.getSend_To_Friend();
		print.getName_Of_Your_Friend_TextField();
		print.getEmail_Address_Of_YourFriend();
		// print.getPrint();
	
	}
	@Test(dependsOnMethods= {"Dresses()"})
	public void Dresses1() {
		driver.get(Url);
		SigninPage sign = new SigninPage(driver);
		String expected = "Sign in";
		System.out.println(expected);
		String  actual= driver.findElement(By.xpath("(//a[@rel='nofollow'])[1]")).getText();
		System.out.println(actual);
		Assert.assertEquals(actual, expected);
		sign.getWomen();
		WomenPage women = new WomenPage(driver);
		String expected1 = "WOMEN";
		System.out.println(expected1);
		String actual1 = driver.findElement(By.xpath("//h2[@class='title_block']")).getText();
		System.out.println(actual1);
		Assert.assertEquals(actual1, expected1);
		women.getDresses();
		// DressesPage dress=new DressesPage(driver);
		DRESSESPages dresses = new DRESSESPages(driver);
		String expected2 = "DRESSES";
		System.out.println(expected2);
		String actual2 = driver.findElement(By.xpath("//h2[@class='title_block']")).getText();
		System.out.println(actual2);
		Assert.assertEquals(actual2, expected2);// static and hard assert and inbuilt class
		dresses.getEvening_Dresses();
		Dreeses_Catalog_Page catalog = new Dreeses_Catalog_Page(driver);
		String expected3 = "EVENING DRESSESThere is 1 product.";
		System.out.println(expected3);
		String actual3 = driver.findElement(By.xpath("//h1[@class='page-heading product-listing']")).getText();
		System.out.println(actual3);
		catalog.getCheckBox_S();
		catalog.getColour_Checkbox_pink();
		catalog.getShort_Dress_ChechBox();
		catalog.getPrinted_Dress();
		PrintedDressPage print = new PrintedDressPage(driver);
		String expected5 = "Printed Chiffon Dress";
		System.out.println(expected5);
		//String actual5 = driver.findElement(By.xpath("//h1[starts-with(text(),'Printed Dress')]")).getText();
		String actual5 = driver.findElement(By.xpath("//h1[starts-with(text(),'Printed')]")).getText();
		System.out.println(actual5);
		Assert.assertEquals(actual5, expected5);
		print.getTweet();
		print.getSize_Dropdown();
		// print.getColour_Pink();
		print.getSend_To_Friend();
		print.getName_Of_Your_Friend_TextField();
		print.getEmail_Address_Of_YourFriend();
		// print.getPrint();
	
	}
}


