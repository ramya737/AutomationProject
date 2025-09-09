package com.AutomationProject.testcases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.AutomationProject.pages.SigninPage;
import com.AutomationProject.pages.TopsPage;
import com.AutomationProject.pages.WomenPage;

public class EmailAddress extends BaseClass {
	@Test
	public void email() {
		driver.get(Url);
		SigninPage sign = new SigninPage(driver);
		String expected = "Sign in";
		System.out.println(expected);
		String actual = driver.findElement(By.xpath("(//a[@rel='nofollow'])[1]")).getText();
		System.out.println(actual);
		Assert.assertEquals(actual, expected);
		sign.getWomen();
		WomenPage women = new WomenPage(driver);
		String expected1 = "Women";
		System.out.println(expected1);
		String actual1 = driver.findElement(By.xpath("//div[@class='breadcrumb clearfix']")).getText();
		System.out.println(actual1);
		women.getTops();
		TopsPage tops = new TopsPage(driver);
		String expet_result = "Tops";
		System.out.println(expet_result);
		String actualRes = driver.findElement(By.xpath("//span[text()='Tops']")).getText();
		System.out.println(actualRes);
		Assert.assertEquals(actualRes, expet_result);
	}

}

