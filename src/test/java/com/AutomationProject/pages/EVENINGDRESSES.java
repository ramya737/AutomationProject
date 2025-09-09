package com.AutomationProject.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EVENINGDRESSES {
	public WebDriver driver;

	public EVENINGDRESSES(WebDriver rdriver) {
		driver = rdriver;
		PageFactory.initElements(rdriver, this);
	}

	@FindBy(id = "layered_id_attribute_group_2")
	WebElement sizeM;

	@FindBy(id = "layered_id_feature_19")
	WebElement ShortDress;

	public void getSizeM() {
		sizeM.click();
	}

	public void getShortDress() {
		ShortDress.click();
	}

}
