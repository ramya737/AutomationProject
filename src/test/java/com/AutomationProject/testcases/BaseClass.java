package com.AutomationProject.testcases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseClass {
	ReadConfig readconfig = new ReadConfig();

	String Url = readconfig.geturl();
	String browser = readconfig.getBrowser();
	public static WebDriver driver;

	
	@BeforeClass
	public void setup() {

	switch (browser.toLowerCase()) {
	case "chrome":
	System.setProperty("webdriver.chrome.driver","C://Users/HP/Desktop/drivers/chromedriver.exe");
	
	// ChromeOptions co=new ChromeOptions();
	// co.addArguments("--remote-allow-origins=*");
	driver = new ChromeDriver();
	break;
	case "msedge":
	System.setProperty("webdriver.chrome.driver",
	"C://Users/Logins/Downloads/chromedriver-win64/chromedriver.exe");
	driver = new ChromeDriver();
	break;
	case "firefox":
	System.setProperty("webdriver.chrome.driver",
	"C://Users/Logins/Downloads/chromedriver-win64/chromedriver.exe");
	driver = new ChromeDriver();
	break;
	default:
	driver = null;
	break;

	}
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@AfterClass
	public void tearDown() {
	//driver.close();
	driver.quit();
	}
}



