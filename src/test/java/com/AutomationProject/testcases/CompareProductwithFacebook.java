package com.AutomationProject.testcases;

import javax.xml.datatype.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.AutomationProject.pages.SigninPage;
import com.AutomationProject.pages.TopsPage;
import com.AutomationProject.pages.TshirtCatalog;
import com.AutomationProject.pages.WomenPage;

public class CompareProductwithFacebook extends BaseClass{
	@Test
	public void Compare() throws InterruptedException   {
		driver.get(Url);
		
		SigninPage sign = new SigninPage(driver);
		String expected="Sign in";
		System.out.println(expected);
		String actual=driver.findElement(By.linkText("Sign in")).getText();
		System.out.println(actual);
		Assert.assertEquals(actual, expected);
		sign.getWomen();
		WomenPage women = new WomenPage(driver);
		String expect="WOMEN ";
		System.out.println(expect);
		String actuals=driver.findElement(By.cssSelector("span.cat-name")).getText();
		System.out.println(actuals);
		Assert.assertEquals(actuals, expect);
		women.getTops();
		TopsPage top = new TopsPage(driver);
		String expects="WOMEN > CATEGORIES TOPS";
		System.out.println(expects);
		//driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
		//explicity wait
		Thread.sleep(3000);
	//	WebDriverWait wait=new WebDriverWait(driver,java.time.Duration.ofSeconds(30));
		//visibility of element web element
	
	//	 wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//span[contains(text(),'Women > Categories Tops')]")));
		//String actualss=driver.findElement(By.xpath("//span[starts-with(@class,'cat-name')]")).getText();
		//String actualss=driver.findElement(By.xpath("//span[ends-with(text(),Tops)]")).getText();
		String actualss=driver.findElement(By.xpath("//h1//span[contains(text(),'Tops')]")).getText();
		// //h1//span[contains(text(),'Tops')]
		//span[ends-with(text(),Tops)]
		System.out.println(actualss);
		
		Assert.assertEquals(actualss, expects);
		top.getTshirts();
		TshirtCatalog tshirt = new TshirtCatalog(driver);
		String expect2="T-shirts";
		System.out.println(expect2);
		String actuals2=driver.findElement(By.linkText("T-shirts")).getText();
		System.out.println(actuals2);
		Assert.assertEquals(actuals2, expect2);
		tshirt.getSize_CheckBox_L();
		tshirt.getCheck_Box_Blue();
		tshirt.getSortSleeve();
		tshirt.getCompare();
		driver.quit();
	}
}


