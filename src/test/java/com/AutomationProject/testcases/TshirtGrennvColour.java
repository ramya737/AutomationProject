package com.AutomationProject.testcases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.AutomationProject.pages.SigninPage;
import com.AutomationProject.pages.TopsPage;
import com.AutomationProject.pages.WomenPage;

public class TshirtGrennvColour extends BaseClass{
	@Test
public void tshirt() {
	driver.get(Url);
	SigninPage sign=new SigninPage(driver);
	String expected="Sign in";
	System.out.println(expected);
	String actual=driver.findElement(By.xpath("//a[@class='login']")).getText();
	System.out.println(actual);
	Assert.assertEquals(actual, expected);
	sign.getWomen();
	WomenPage women=new WomenPage(driver);
	String actual1=driver.findElement(By.xpath("//span[@class='cat-name']")).getText();
	System.out.println(actual1);
	String expected1="WOMEN ";
	System.out.println(expected1);
	Assert.assertEquals(actual1, expected1);
	women.getTops();
	TopsPage tops=new TopsPage(driver);
	String actual2=driver.findElement(By.xpath("//h1[@class='page-heading product-listing']")).getText();
	System.out.println("");
	String expected2="TOPS ";
	Assert.assertEquals(actual2, expected2);
	tops.getTshirts();
	tops.getSize_s();
	}
	}
