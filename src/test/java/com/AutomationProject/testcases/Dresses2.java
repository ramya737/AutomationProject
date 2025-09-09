package com.AutomationProject.testcases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.AutomationProject.pages.SigninPage;
import com.AutomationProject.pages.WomenPage;

public class Dresses2 extends BaseClass{
	@Test
	public void WithDifferentColours() {
		driver.get(Url);

		SigninPage sign = new SigninPage(driver);
		String expected = "Sign in";
		System.out.println(expected);
		String actual = driver.findElement(By.linkText("Sign in")).getText();
		System.out.println(actual);
		Assert.assertEquals(actual, expected);
		sign.getWomen();

		WomenPage women = new WomenPage(driver);
		String expected1 = "WOMEN ";
		System.out.println(expected1);
		String actual1 = driver.findElement(By.xpath("//span[starts-with(text(),'Women')]")).getText();
		System.out.println(actual1);
		Assert.assertEquals(actual1, expected1);
	}
}
