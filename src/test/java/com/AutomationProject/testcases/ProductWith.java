package com.AutomationProject.testcases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

import com.AutomationProject.pages.SigninPage;
import com.AutomationProject.pages.TshirtCatalog;

public class ProductWith extends BaseClass {
	@Test(priority=1)
public void method() {
	driver.get(Url);
	SigninPage sign=new SigninPage(driver);
	String expected="Sign in";
	String actual=driver.findElement(By.linkText("Sign in")).getText();
	Assert.assertEquals(actual, expected);
	//sign.getTSHIRTS();
	sign.getWomen();
	//TshirtCatalog  tshirt=new TshirtCatalog(driver);
	
	//String expected1="T-SHIRTS";
	//String actual1=driver.findElement(By.xpath("//span[starts-with(text(),'T-shirts')] )[1]")).getText();
	//Assert.assertEquals(actual1, expected1);
	

}
	
	@Ignore 
	@Test(priority=2)
	public void method1() {
		driver.get(Url);
		SigninPage sign=new SigninPage(driver);
		String expected="Sign in";
		String actual=driver.findElement(By.linkText("Sign")).getText();
		Assert.assertEquals(actual, expected);
		//sign.getTSHIRTS();
		sign.getWomen();
		//TshirtCatalog  tshirt=new TshirtCatalog(driver);
		
		//String expected1="T-SHIRTS";
		//String actual1=driver.findElement(By.xpath("//span[starts-with(text(),'T-shirts')] )[1]")).getText();
		//Assert.assertEquals(actual1, expected1);
		

	}
}