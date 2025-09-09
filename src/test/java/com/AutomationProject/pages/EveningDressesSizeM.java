package com.AutomationProject.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EveningDressesSizeM {
	public WebDriver driver;

	public EveningDressesSizeM(WebDriver rdriver) {
		driver = rdriver;
		PageFactory.initElements(rdriver, this);
	}
@FindBy(id="layered_id_feature_19")
WebElement ShortDress1;
@FindBy(xpath="(//a[@title='Printed Dress'])[1]")
WebElement PrintedDress;
public void getPrintedDress() {
	PrintedDress.click();
}
public void getShortDress1() {
	ShortDress1.click();
}
}