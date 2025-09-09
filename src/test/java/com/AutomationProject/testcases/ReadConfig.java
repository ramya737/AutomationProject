package com.AutomationProject.testcases;

import java.io.FileInputStream;
import java.util.Properties;

public class ReadConfig {
	Properties property;

	public ReadConfig() {
	try {
	property = new Properties();
	FileInputStream fis = new FileInputStream("./Configurations/Configuration.property");
	property.load(fis);
	}catch(Exception e) {
	e.printStackTrace();
	}
	}

	public String geturl() {

	String baseUrl = property.getProperty("Url");
	if (baseUrl != null)
	return baseUrl;
	else
	throw new RuntimeException("baseUrl is not specified in config file");
	}

	public String getBrowser() {
	String browser = property.getProperty("browser");
	if (browser != null)
	return browser;
	else
	throw new RuntimeException("Browser is not specified in config file");

	}

	}







