package com.AutomationProject.testcases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.AutomationProject.pages.SigninPage;
import com.AutomationProject.pages.TopsPage;
import com.AutomationProject.pages.WomenPage;


public class ProductChange extends BaseClass{
	@Test
	public void size() {
		driver.get(Url);
		//validation for each page
		//always start with "h1" tag for page validation
		SigninPage sign = new SigninPage(driver);
		String expected = "Sign in";//Application
		System.out.println(expected);
		String actual = driver.findElement(By.xpath("(//a[@rel='nofollow'])[1]")).getText();//code selenium
		System.out.println(actual);
		Assert.assertEquals(actual,expected);
		sign.getWomen();
		//validation for each page
		//always start with "h1" tag for page validation
		WomenPage women = new WomenPage(driver);
		String expected1 = "WOMEN There are 7 products";
		System.out.println(expected1);
		String actual1 = driver.findElement(By.xpath("//h1[@class='page-heading product-listing']")).getText();
		System.out.println(actual1);
		Assert.assertEquals(actual1,expected1);
		women.getTops();
		//validation for each page
		//always start with "h1" tag for page validation
		TopsPage top = new TopsPage(driver);
		String expet_result = "Tops";
		System.out.println(expet_result);
		String actualRes = driver.findElement(By.xpath("(//h1[@class='page-heading product-listing']/span)[1]")).getText();
		System.out.println(actualRes);
		Assert.assertEquals(actualRes,expet_result);
		top.getTshirts();}
		
		}
