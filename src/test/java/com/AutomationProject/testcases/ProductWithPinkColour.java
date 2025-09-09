package com.AutomationProject.testcases;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.AutomationProject.pages.SigninPage;
import com.AutomationProject.pages.TopsPage;
import com.AutomationProject.pages.TshirtCatalog;
import com.AutomationProject.pages.WomenPage;

public class ProductWithPinkColour extends BaseClass{
	@Test
public void Search() throws InterruptedException, IOException {
	driver.get(Url);
	SigninPage sign=new SigninPage(driver);
	String actual=driver.findElement(By.linkText("Sign in")).getText();
	System.out.println(actual);
	String expected="Sign in";
	System.out.println(expected);
	Assert.assertEquals(actual,expected);
	sign.getWomen();
	//Screenshot OF section/portion of the page
		WebElement section=driver.findElement(By.id("categories_block_left"));
		File src1=section.getScreenshotAs(OutputType.FILE);
		File trg1=new File(".\\Screenshots\\Sign in with.png");//folder name and give file name
		FileUtils.copyFile(src1,trg1);
	WomenPage women=new WomenPage(driver);
	String actual1=driver.findElement(By.xpath("//h1[@class='page-heading product-listing']//span[1]")).getText();
	System.out.println(actual1);
	String expected1="WOMEN ";
	System.out.println(expected1);
	Assert.assertEquals(actual1,expected1);
	women.getTops();
	TopsPage top=new TopsPage(driver);
	Thread.sleep(3000);
	String actual11=driver.findElement(By.xpath("//h1[@class='page-heading product-listing']//span[1]")).getText();
	System.out.println(actual11);
	String expected11="WOMEN > CATEGORIES TOPS";
	System.out.println(expected11);
	Assert.assertEquals(actual11,expected11);
	top.getTshirts();
	TshirtCatalog tshirt=new TshirtCatalog (driver);
	String actual111=driver.findElement(By.xpath("//h1[@class='page-heading product-listing']//span[1]")).getText();
	System.out.println(actual111);
	String expected111="TOPS ";
	System.out.println(expected111);
	Assert.assertEquals(actual111,expected111);
	tshirt.getSize_CheckBox_L();
	tshirt.getProduct();
}
}
