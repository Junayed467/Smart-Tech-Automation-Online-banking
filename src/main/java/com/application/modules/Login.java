package com.application.modules;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.asserts.SoftAssert;

import com.manage.BaseConfig;
import com.manage.DriverManager;
import com.selenium.pageobjectmodel.SeleniumPageObjectModel;

public class Login {
	
	
	public WebDriver getLogin() {
		
		WebDriver driver = DriverManager.getBrowser("Chrome");
		driver.manage().window().maximize();
		
		driver.get(BaseConfig.getConfig("URL"));
		
		
		//SeleniumPageObjectModel pom = new SeleniumPageObjectModel(driver);
		//pom is the same as new new SeleniumPageObjectModel so you can use new SeleniumPageObjectModel
		new SeleniumPageObjectModel(driver).getUser().sendKeys(BaseConfig.getConfig("USER_NAME"));
		new SeleniumPageObjectModel(driver).getPassword().sendKeys(BaseConfig.getConfig("PASSWORD"));
		new SeleniumPageObjectModel(driver).getLogin().click();
		
		boolean status = new SeleniumPageObjectModel(driver).getLogOut().isDisplayed();
		
		SoftAssert sa = new SoftAssert();
		sa.assertEquals(status, true);
		sa.assertAll();
		
		//driver.quit();
		return driver;
	}

}
