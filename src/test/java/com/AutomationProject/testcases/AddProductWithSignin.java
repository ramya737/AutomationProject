package com.AutomationProject.testcases;

import org.testng.annotations.Test;

import com.AutomationProject.pages.RegistrationPage;
import com.AutomationProject.pages.SigninPage;

public class AddProductWithSignin extends BaseClass {
	@Test
	public void addProduct() {
		driver.get(Url);
		SigninPage sign = new SigninPage(driver);
		sign.getSignin();
		sign.getEmail_aadress_TextField("ramyadaverashetty24gmail.com");
		sign.getCreate_an_account();
		RegistrationPage registration = new RegistrationPage(driver);
		registration.getFirst_name_TextField("Ramya");
		// registration.getLast_name_TextField("Daverashetty");

		registration.getEmail_TextField("ramyadaverashetty24gmail.com");
		registration.getPassword_TextField("AADITRI");
		registration.getRegister();
	}
}

