package com.AutomationProject.testcases;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.AutomationProject.pages.SigninPage;

public class EmailAadress extends BaseClass {
	@Test
	public void Signin() {
		driver.get(Url);
		SigninPage sign = new SigninPage(driver);
		String expected = "Gagan sripathi";
		String actual = driver.findElement(By.xpath("(//a[@rel='nofollow'])[1]")).getText();
		System.out.println(actual);
		// Assert.assertEquals(actual, expected);
	}
}

