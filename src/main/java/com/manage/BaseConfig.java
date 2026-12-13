package com.manage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class BaseConfig {
	
	public static String getConfig(String key)  {//static = yes
		
		String path = "/Users/junayed/eclipse-workspace/Automation-Online-Banking-Second/src/main/resources/config.properties";
		File file = new File(path);
		FileInputStream fis = null;
		try {
			fis = new FileInputStream(file);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		Properties pro = new Properties();
		try {
			pro.load(fis);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		//String key is what you want to show from config.properites(url, user, or pass. Since it is illegal to show direct username and passowrd)
		String value = pro.get(key).toString(); //Object --> String = toString()
		
		
		return value;
	}
	
	

}
