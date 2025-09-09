package com.AutomationProject.testcases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.AutomationProject.pages.SigninPage;
import com.AutomationProject.pages.TopsPage;
import com.AutomationProject.pages.WomenPage;

public class ProductSearch extends BaseClass{

@Test
public void Search() {
	driver.get(Url);
	SigninPage sign=new SigninPage(driver);
	String actual=driver.findElement(By.linkText("Sign in")).getText();
	System.out.println(actual);
	String expected="Sign in";
	System.out.println(expected);
	Assert.assertEquals(expected, actual);
	sign.getWomen();
	WomenPage women=new WomenPage(driver);
	String actual1=driver.findElement(By.xpath("//span[contains(@class,'cat-name')]")).getText();
	System.out.println(actual1);
	String expected1="WOMEN ";
	System.out.println(expected1);
	Assert.assertEquals(expected1, actual1);
	women.getTops();
	TopsPage tops=new TopsPage(driver);
	String actual2=driver.findElement(By.xpath("//h1[contains(@class,'page-heading product-listing')]")).getText();
	System.out.println(actual2);
	String expected2="TOPS";
	System.out.println(expected2);
	
	
	
	
	
	
	
	
	
	
}
}