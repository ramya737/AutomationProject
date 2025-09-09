package com.AutomationProject.testcases;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.AutomationProject.pages.DRESSESPages;
import com.AutomationProject.pages.Dreeses_Catalog_Page;
import com.AutomationProject.pages.PrintedDressPage;
import com.AutomationProject.pages.SigninPage;
import com.AutomationProject.pages.WomenPage;

public class PrintTheProductImage extends BaseClass {
	@Test
	public void print() throws IOException {
		driver.get(Url);
		SigninPage sign = new SigninPage(driver);
		String expected = "Sign in";
		System.out.println(expected);
		String actual=driver.findElement(By.linkText("Sign in")).getText();
		System.out.println(actual);
		Assert.assertEquals(actual, expected);
		sign.getWomen();
		WomenPage women = new WomenPage(driver);
		String expected1 = "WOMEN";
		System.out.println(expected1);
		String actual1 = driver.findElement(By.xpath("//h2[@class='title_block']")).getText();
		System.out.println(actual1);
		Assert.assertEquals(actual1, expected1);// static and hard assert and inbuild class
		women.getDresses();
		WebElement ele=driver.findElement(By.xpath("//a[@class='product_img_link'])[1]"));
		File src2=ele.getScreenshotAs(OutputType.FILE);
		File trg2=new File(".\\Screenshots\\WomenDress.png");//folder name and give file name
		FileUtils.copyFile(src2,trg2);
		//DressesPage dress=new DressesPage(driver);
		DRESSESPages dresses = new DRESSESPages(driver);
		String expected2 = "DRESSES";
		System.out.println(expected2);
		String actual2 = driver.findElement(By.xpath("//h2[@class='title_block']")).getText();
		System.out.println(actual2);
		Assert.assertEquals(actual2, expected2);
		dresses.getEvening_Dresses();
		Dreeses_Catalog_Page catalog = new Dreeses_Catalog_Page(driver);
		String expected3 = "EVENING DRESSES ";
		System.out.println(expected2);
		String actual3 = driver.findElement(By.xpath("(//span[starts-with(text(),'Evening Dresses')])[2]")).getText();
		System.out.println(actual3);
		Assert.assertEquals(actual3, expected3);
		catalog.getCheckBox_S();
		catalog.getColour_Checkbox_pink();
		catalog.getShort_Dress_ChechBox();
		catalog.getPrinted_Dress();
		PrintedDressPage print = new PrintedDressPage(driver);
		String expected4= "Printed Dress";
		System.out.println(expected2);
		String actual4 = driver.findElement(By.xpath("//h1[starts-with(text(),'Printed')]")).getText();
		System.out.println(actual3);
		Assert.assertEquals(actual3, expected3);
		print.getTweet();
		print.getSize_Dropdown();
		print.getPrint();

	}

}
