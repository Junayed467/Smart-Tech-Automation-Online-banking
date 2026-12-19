package com.application.modules;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.asserts.SoftAssert;

import com.selenium.pageobjectmodel.SeleniumPageObjectModel;

public class Account extends Login {// extends = make relation -> inheritance
	WebDriver driver;
	SeleniumPageObjectModel pom;
	int a =10;
	public void getAccount() {
		Login ac11 = new Account();// 2nd child= good (child & Parent go to mall = who pay)
		driver = ac11.getLogin();
		pom= new SeleniumPageObjectModel(driver);
		// account code
		pom.getAccountBtn().click();
	}// end

	public void accountTable() {
		// Locate all table rows = table/tbody/tr/td
        List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));
        SoftAssert sa = new SoftAssert();
        // Loop through rows, skip header
        for (int i = 0; i < rows.size(); i++) {//each row
        	List<WebElement> columns = rows.get(i).findElements(By.xpath("./td"));
            //find column based on row
           // each row =rows.get(i);
            //column =rows.get(i).finfElements(By.xpath(.//td))
            if (columns.size() >= 3) {

                String accountNumber = columns.get(0).getText().trim();
                String accountType = columns.get(1).getText().trim();
                String balance = columns.get(2).getText().trim();

                System.out.println("Account Number: " + accountNumber);
                System.out.println("Account Type: " + accountType);
                System.out.println("Balance: " + balance);

                System.out.println("----------------------");
                sa.assertEquals(columns.size(), 3);
            }
        }
        sa.assertEquals(rows.size(), 2);
        sa.assertAll();
	driver.quit();	
	}
	//2023-06-01 - Salary Deposit = $2000
	public void getAccountDetailsStatements() {
	List<WebElement> detailStatment	=driver.findElements(By.xpath("//*[@id='Details_Statements']/li"));
	
	System.out.println("rows/line count ="+detailStatment.size());
	int totalincome =0;
	int totalexpences =0;//variable/reference = holder of single data
	
	for(int i=0;i<detailStatment.size();i++) {//start start
		String eachlineText =detailStatment.get(i).getText();//1-> each line text
		String onlyValue =eachlineText.split("=")[1];//2 -> only value
		if(onlyValue.contains("-")) {// if - sign then expenses
			System.out.println("Expences ="+onlyValue.replaceAll("\\W", ""));
			totalexpences =totalexpences + Integer.parseInt(onlyValue.replaceAll("\\W", ""));
		}else {
			System.out.println("Income ="+onlyValue.replaceAll("\\W", ""));
			totalincome =totalincome + Integer.parseInt(onlyValue.replaceAll("\\W", ""));
		}
		
	}//end loop
	
	System.out.println("Total Income = "+totalincome);//Actual
	System.out.println("Total Expences = "+totalexpences);//Actual
	
	//validation: Expected income =2000 & Expenses =330
	SoftAssert sa = new SoftAssert();
	sa.assertEquals(detailStatment.size(), 4);
	sa.assertEquals(totalincome, 2000);//Actual,Expected ==> int,int
	sa.assertEquals(totalexpences, 330);
	sa.assertAll();
	driver.quit();
	}
	
	public void getAccountMonthlyStatements() {
		List<WebElement> monthlyStatment	=driver.findElements(By.xpath("//*[@id='Monthly_Statements']/li"));
		
		System.out.println("Line Count = " + monthlyStatment.size());
		
		int totalBalance = 0;
		
		for(int i = 0; i< monthlyStatment.size(); i++) {
			
			String line = monthlyStatment.get(i).getText();//each line of monthly statement
			String Value =line.split("=")[1]; // Balance Value only 
			
			totalBalance = totalBalance + Integer.parseInt(Value.replaceAll("\\W", ""));
			
			System.out.println(line);
		}
		
		System.out.println("Total Balance from April 2023 - June 2023 = " + totalBalance);
		
		//validation: Expected balance = 4500
		SoftAssert validation = new SoftAssert();
		validation.assertEquals(monthlyStatment.size(), 3);
		validation.assertEquals(totalBalance, 4500);
		validation.assertAll();
		
	driver.quit();
	}
	
	public void getAccountYearlyStatements() {
		List<WebElement> yearlyStatement	=driver.findElements(By.xpath("//*[@id='Yearly_Statements']/li"));
		
		System.out.println("Line Count = " + yearlyStatement.size());
		
		int totalBalance = 0;
		
		for(int i = 0;i < yearlyStatement.size(); i++ ) {
			String line = yearlyStatement.get(i).getText();//each line of yearly statement
			String balance = line.split("=")[1]; //each individual balance value only
			
			totalBalance = totalBalance + Integer.parseInt(balance.replaceAll("\\W", "")); //getting value without signs($)
			
			System.out.println(line);
		}
		
		System.out.println("Total Balance from 2021-2023: " + totalBalance);
		
		//SoftAssert Validation: Expected total balance = 3500
		SoftAssert validation = new SoftAssert();
		validation.assertEquals(yearlyStatement.size(), 3);
		validation.assertEquals(totalBalance, 3500);
		validation.assertAll();
		
	driver.quit();	
	}
	
	
		

}