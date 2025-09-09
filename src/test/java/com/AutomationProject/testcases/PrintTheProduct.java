package com.AutomationProject.testcases;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.AutomationProject.pages.DRESSESPages;
import com.AutomationProject.pages.EVENINGDRESSES;
import com.AutomationProject.pages.EveningDressesSizeM;
import com.AutomationProject.pages.PrintedDressPage;
import com.AutomationProject.pages.SigninPage;
import com.AutomationProject.pages.WomenPage;

public class PrintTheProduct extends BaseClass{
	@Test
public void main() throws IOException {
	driver.get(Url);
	//Full page screenshot
	TakesScreenshot ts=(TakesScreenshot)driver;
	//source File
	File src=ts.getScreenshotAs(OutputType.FILE);
	//target file
	File trg=new File(".\\Screenshots\\homepage.png");//folder name and give file name
	FileUtils.copyFile(src,trg);
	
	SigninPage sign=new SigninPage(driver);
	String expected="Sign in";
	System.out.println(expected);
	String actual=driver.findElement(By.xpath("//a[@class='login']")).getText();
	System.out.println(actual);
	
	//Screenshot OF section/portion of the page
	WebElement section=driver.findElement(By.xpath("//a[@class='login']"));
	File src1=section.getScreenshotAs(OutputType.FILE);
	File trg1=new File(".\\Screenshots\\sign in.png");//folder name and give file name
	FileUtils.copyFile(src1,trg1);
	
	
	Assert.assertEquals(actual, expected);
	sign.getWomen();
	WomenPage women=new WomenPage(driver);
	String expected1="WOMEN ";
	System.out.println(expected1);
	String actual1=driver.findElement(By.xpath("//span[@class='cat-name']")).getText();
	System.out.println(actual1);
	Assert.assertEquals(actual1, expected1);
	women.getDresses();
	DRESSESPages dress=new DRESSESPages(driver);
	String expected2="DRESSES ";
	System.out.println(expected2);
	String actual2=driver.findElement(By.xpath("(//span[starts-with(text(),'Dresses')])[2]")).getText();
	System.out.println(actual2);
	Assert.assertEquals(actual2, expected2);
	dress.getEvening_Dresses();
	EVENINGDRESSES evening=new EVENINGDRESSES(driver);
	String expected3="EVENING DRESSES ";
	System.out.println(expected3);
	String actual3=driver.findElement(By.xpath("(//span[starts-with(text(),'Evening Dresses')])[2]")).getText();
	System.out.println(actual3);
	Assert.assertEquals(actual3, expected3);
	evening.getSizeM();
	EveningDressesSizeM dress1=new EveningDressesSizeM(driver);
	String expected4="EVENING DRESSES ";
	System.out.println(expected4);
	String actual4=driver.findElement(By.xpath("(//span[starts-with(text(),'Evening Dresses')])[2]")).getText();
	System.out.println(actual4);
	Assert.assertEquals(actual4, expected4);
	dress1.getPrintedDress();
	PrintedDressPage print=new PrintedDressPage(driver);
	String expected5="Printed Dress";
	System.out.println(expected5);
	String actual5=driver.findElement(By.xpath("//h1[@itemprop='name']")).getText();
	
	
	System.out.println(actual5);
	Assert.assertEquals(actual5, expected5);
	//element capturing
		WebElement ele=driver.findElement(By.xpath("//h1[@itemprop='name']"));
		File src2=ele.getScreenshotAs(OutputType.FILE);
		File trg2=new File(".\\Screenshots\\print.png");//folder name and give file name
		FileUtils.copyFile(src2,trg2);
	print.getColour_Pink();
	print.getTweet();

}
}