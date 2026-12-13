package com.manage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;

public class DriverManager {
	
	static WebDriver driver; //if method static then global must be static
	
	public static WebDriver getBrowser(String browserName) {
		
		if(browserName.contains("Chrome")) {
			 driver = new ChromeDriver();
		}
		if(browserName.contains("Safari")) {
			 driver = new SafariDriver();
		}
		if(browserName.contains("IE")) {
			 driver = new InternetExplorerDriver();
		}
		if(browserName.contains("Edge")) {
			 driver = new EdgeDriver();
		}
		return driver;
	}

}
