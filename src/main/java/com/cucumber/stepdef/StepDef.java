
package com.cucumber.stepdef;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.asserts.SoftAssert;

import com.manage.BaseConfig;
import com.manage.DriverManager;
import com.selenium.pageobjectmodel.SeleniumPageObjectModel;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDef {

    WebDriver driver;

    @Given("Open the Browser")
    public void open_the_browser() {

        driver = DriverManager.getBrowser("Chrome");
        driver.manage().window().maximize();

    }

    @Given("Go to application")
    public void go_to_application() {

        driver.get(BaseConfig.getConfig("URL"));

    }

    @When("User able to go to login page")
    public void user_able_to_go_to_login_page() {

    }

    @When("put user {string}")
    public void put_user(String user) {

        System.out.println("User value from feature = " + user);

        new SeleniumPageObjectModel(driver)
            .getUser()
            .sendKeys(BaseConfig.getConfig(user));

    }

    @When("put Password {string}")
    public void put_password(String password) {

        System.out.println("Pass value from feature = " + password);

        new SeleniumPageObjectModel(driver)
            .getPassword()
            .sendKeys(BaseConfig.getConfig(password));

    }

    @When("click login btn")
    public void click_login_btn() {

        new SeleniumPageObjectModel(driver)
            .getLogin()
            .click();

    }

    @Then("user able to validate login success or failed based on {string} and {string}")
    public void user_able_to_validate_login_success_or_fail(
            String user, String pass) {

        SoftAssert sa = new SoftAssert();

        if (user.equals("USER_NAME") && pass.equals("PASSWORD")) {

            boolean logOutBtnIsDisplayed =
                    new SeleniumPageObjectModel(driver)
                    .getLogOut()
                    .isDisplayed();

            sa.assertEquals(logOutBtnIsDisplayed, true);

        } else {

            Alert obj = driver.switchTo().alert();

            String alertText = obj.getText();

            obj.accept();

            sa.assertEquals(
                    alertText,
                    "Invalid username or password"
            );

        }

        sa.assertAll();

    }

    @Then("close all browser")
    public void close_all_browser() {

        driver.quit();

    }//End of LoginScenarioOutline.feature file StepDef 
    
   
    //Start of Account.feature file StepDef
    @Given("Open browser")
    public void open_browser() {
    	
    	driver = DriverManager.getBrowser("Chrome");
        driver.manage().window().maximize();
        
    }

    @When("Need Login with valid credential")
    public void need_login_with_valid_credential() {
    	
    	new SeleniumPageObjectModel(driver).getUser().sendKeys(BaseConfig.getConfig("USER_NAME"));
		new SeleniumPageObjectModel(driver).getPassword().sendKeys(BaseConfig.getConfig("PASSWORD"));
		new SeleniumPageObjectModel(driver).getLogin().click();
          
		boolean status = new SeleniumPageObjectModel(driver).getLogOut().isDisplayed();
		
		SoftAssert sa = new SoftAssert();
		sa.assertEquals(status, true);
		sa.assertAll();
    }

    @When("Go to Account page")
    public void go_to_account_page() {
        
    	new SeleniumPageObjectModel(driver).getAccountBtn().click();
    }

    @Then("Table display or not")
    public void table_display_or_not() {
        
    	 List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));
    	 
    	 SoftAssert sa = new SoftAssert();

         // Loop through rows, skip header
         for (int i = 0; i < rows.size(); i++) {//each row

         	List<WebElement> columns = rows.get(i).findElements(By.xpath("./td"));
         	
         	sa.assertEquals(columns.size(), 3);
         }
         
         sa.assertEquals(rows.size(), 2);
         sa.assertAll();
    }

    @Then("Validate test data match with {string},{string},{string}")
    public void validate_test_data_match_with(String accountNumber, String accountType, String balance) {
        
    	SoftAssert sa = new SoftAssert();

        List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));

        for (int i = 0; i < rows.size(); i++) {

            List<WebElement> columns = rows.get(i).findElements(By.xpath("./td"));

            if (columns.get(0).getText().trim().equals(accountNumber)) {

                sa.assertEquals(columns.get(1).getText().trim(), accountType);
                sa.assertEquals(columns.get(2).getText().trim(), balance);

            }
        }

        System.out.println("Account table positive test case pass");

        sa.assertAll();
    
    }

    @Then("Close browser")
    public void close_browser() {
        
        driver.quit();
    }

    @Then("Validate test data not match with {string},{string},{string}")
    public void validate_test_data_not_match_with(String accountNumber, String accountType, String balance) {
        
    	SoftAssert sa = new SoftAssert();

        List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));

        for (int i = 0; i < rows.size(); i++) {

            List<WebElement> columns = rows.get(i).findElements(By.xpath("./td"));
            
            //notEquals will recognize the expected does not match actual
            sa.assertNotEquals(columns.get(0).getText().trim(), accountNumber);
            sa.assertNotEquals(columns.get(1).getText().trim(), accountType);
            sa.assertNotEquals(columns.get(2).getText().trim(), balance);

        }

        sa.assertAll();
    }

    @Then("Detail staement display or not")
    public void detail_staement_display_or_not() {
        
    	List<WebElement> detailStatment	=driver.findElements(By.xpath("//*[@id='Details_Statements']/li"));
    
    	int totalincome =0;
    	int totalexpences =0;//variable/reference = holder of single data
    	
    	for(int i=0;i<detailStatment.size();i++) {//start start
    		String eachlineText =detailStatment.get(i).getText();//1-> each line text
    		String onlyValue =eachlineText.split("=")[1];//2 -> only value
    		if(onlyValue.contains("-")) {// if - sign then expenses
    			totalexpences =totalexpences + Integer.parseInt(onlyValue.replaceAll("\\W", ""));
    		}else {
    			totalincome =totalincome + Integer.parseInt(onlyValue.replaceAll("\\W", ""));
    		}
    		
    	}//end loop
    	
    	//validation: Expected income =2000 & Expenses =330
    	SoftAssert sa = new SoftAssert();
    	sa.assertEquals(detailStatment.size(), 4);
    	sa.assertEquals(totalincome, 2000);//Actual,Expected ==> int,int
    	sa.assertEquals(totalexpences, 330);
    	sa.assertAll();
    }

    @Then("Validate data match with {string},{string}")
    public void validate_data_match_with(String income, String expences) {
        
    	List<WebElement> detailStatment	=driver.findElements(By.xpath("//*[@id='Details_Statements']/li"));
        
    	int totalincome =0;
    	int totalexpences =0;//variable/reference = holder of single data
    	
    	for(int i=0;i<detailStatment.size();i++) {//start start
    		String eachlineText =detailStatment.get(i).getText();//1-> each line text
    		String onlyValue =eachlineText.split("=")[1];//2 -> only value
    		if(onlyValue.contains("-")) {// if - sign then expenses
    			totalexpences =totalexpences + Integer.parseInt(onlyValue.replaceAll("\\W", ""));
    		}else {
    			totalincome =totalincome + Integer.parseInt(onlyValue.replaceAll("\\W", ""));
    		}
    		
    	}//end loop
    	
    	//validation: Expected income =2000 & Expenses =330
    	SoftAssert sa = new SoftAssert();
    	sa.assertEquals(totalincome, Integer.parseInt(income));
    	sa.assertEquals(totalexpences, Integer.parseInt(expences));
    	
    	System.out.println("Total Correct Income = " + totalincome + " Positive test case income = " + Integer.parseInt(income));
    	System.out.println("Total Correct Expences = " + totalexpences + " Positive test case expences = "+ Integer.parseInt(expences));
    	System.out.println("Test PASS: execpted = actual");
    	
    	sa.assertAll();
    }

    @Then("Validate data not match with {string},{string}")
    public void validate_data_not_match_with(String income, String expences) {
    	List<WebElement> detailStatment	=driver.findElements(By.xpath("//*[@id='Details_Statements']/li"));
        
    	int totalincome =0;
    	int totalexpences =0;//variable/reference = holder of single data
    	
    	for(int i=0;i<detailStatment.size();i++) {//start start
    		String eachlineText =detailStatment.get(i).getText();//1-> each line text
    		String onlyValue =eachlineText.split("=")[1];//2 -> only value
    		if(onlyValue.contains("-")) {// if - sign then expenses
    			totalexpences =totalexpences + Integer.parseInt(onlyValue.replaceAll("\\W", ""));
    		}else {
    			totalincome =totalincome + Integer.parseInt(onlyValue.replaceAll("\\W", ""));
    		}
    		
    	}//end loop
    	
    	//validation: Expected income =2000 & Expenses =330
    	SoftAssert sa = new SoftAssert();
    	sa.assertEquals(detailStatment.size(), 4);
    	sa.assertNotEquals(totalincome, Integer.parseInt(income));
    	sa.assertNotEquals(totalexpences, Integer.parseInt(expences));
    	
    	System.out.println("Total Correct Income = " + totalincome + " Negative test case income = " + Integer.parseInt(income));
    	System.out.println("Total Correct Expences = " + totalexpences + " Negative test case expences = "+ Integer.parseInt(expences));
    	System.out.println("Test PASS: execpted does not equal actual");
    
    	
    	sa.assertAll();
        
    }

    @Then("Monthly statement display or not")
    public void monthly_statement_display_or_not() {
        
    	List<WebElement> monthlyStatment =driver.findElements(By.xpath("//*[@id='Monthly_Statements']/li"));
		
		int totalBalance = 0;
		
		for(int i = 0; i< monthlyStatment.size(); i++) {
			
			String line = monthlyStatment.get(i).getText();//each line of monthly statement
			String Value =line.split("=")[1]; // Balance Value only 
			
			totalBalance = totalBalance + Integer.parseInt(Value.replaceAll("\\W", ""));
			
		}
		
		//validation: Expected balance = 4500
		SoftAssert validation = new SoftAssert();
		validation.assertEquals(monthlyStatment.size(), 3);
		validation.assertEquals(totalBalance, 4500);
		validation.assertAll();
    }

    @Then("Validate data match with {string}, {string}, {string}")
    public void validate_data_match_with(String month, String year, String value) {
       
		List<WebElement> monthlyStatment = driver.findElements(By.xpath("//*[@id='Monthly_Statements']/li"));

	    SoftAssert validation = new SoftAssert();

	    for(int i = 0; i < monthlyStatment.size(); i++) {

	        String line = monthlyStatment.get(i).getText();

	        String actualMonth = line.split(" ")[0];
	        String actualYear = line.split(" ")[1];
	        String actualValue = line.split("=")[1].replaceAll("\\W", "").trim();

	        if(actualMonth.equals(month)) {

	            validation.assertEquals(actualYear, year);
	            validation.assertEquals(actualValue, value);
	            
	            System.out.println("Expected Month: " + month + " | Actual Month: " + actualMonth);
	            System.out.println("Expected Year: " + year + " | Actual Year: " + actualYear);
	            System.out.println("Expected Balance: " + value + " | Actual Balance: " + actualValue);

	        }
	    }
	   System.out.println("Monthly Statement Positive Test case passed");
	    validation.assertAll();
    }

    @Then("Validate test data does not match with {string}, {string}, {string}")
    public void validate_test_data_does_not_match_with(String month, String year, String value) {
        
    	List<WebElement> monthlyStatment = driver.findElements(By.xpath("//*[@id='Monthly_Statements']/li"));

	    SoftAssert validation = new SoftAssert();

	    for(int i = 0; i < monthlyStatment.size(); i++) {

	        String line = monthlyStatment.get(i).getText();

	        String actualMonth = line.split(" ")[0];
	        String actualYear = line.split(" ")[1];
	        String actualValue = line.split("=")[1].replaceAll("\\W", "").trim();

	        if(actualMonth.equals(month)) {

	            validation.assertNotEquals(actualYear, year);
	            validation.assertNotEquals(actualValue, value);
	        }
	        System.out.println("Expected Month: " + month + " | Actual Month: " + actualMonth);
            System.out.println("Expected Year: " + year + " | Actual Year: " + actualYear);
            System.out.println("Expected Balance: " + value + " | Actual Balance: " + actualValue);
	    }
	   System.out.println("Monthly Statement Negative Test case passed since expected does not equal actual");
	   validation.assertAll();   
    }

    @Then("Yearly statement display or not")
    public void yearly_statement_display_or_not() {
        
    	List<WebElement> yearlyStatement =driver.findElements(By.xpath("//*[@id='Yearly_Statements']/li"));
		
		int totalBalance = 0;
		
		for(int i = 0;i < yearlyStatement.size(); i++ ) {
			String line = yearlyStatement.get(i).getText();//each line of yearly statement
			String balance = line.split("=")[1]; //each individual balance value only
			
			totalBalance = totalBalance + Integer.parseInt(balance.replaceAll("\\W", "")); //getting value without signs($)
		}
				
		//SoftAssert Validation: Expected total balance = 3500
		SoftAssert validation = new SoftAssert();
		validation.assertEquals(yearlyStatement.size(), 3);
		validation.assertEquals(totalBalance, 3500);
		validation.assertAll();  
    }

    @Then("Validate test data match with {string}, {string}")
    public void validate_test_data_match_with(String year, String amount) {
    	  List<WebElement> yearlyStatement = driver.findElements(By.xpath("//*[@id='Yearly_Statements']/li"));
    	    SoftAssert validation = new SoftAssert();

    	    for (int i = 0; i < yearlyStatement.size(); i++) {
    	        String line = yearlyStatement.get(i).getText();
    	        String actualYear = line.split("-")[0].trim();
    	        String actualBalance = line.split("=")[1].replaceAll("\\W", "").trim();

    	        if (actualYear.equals(year.trim())) {
    	            validation.assertEquals(actualBalance, amount.trim());

    	            System.out.println("Expected Year: " + year + " | Actual Year: " + actualYear);
    	            System.out.println("Expected Balance: " + amount + " | Actual Balance: " + actualBalance);
    	        }
    	    }

    	    validation.assertAll();
    }

    @Then("Validate test data does not match with {string}, {string}")
    public void validate_test_data_does_not_match_with(String year, String amount) {
    	
    	List<WebElement> yearlyStatement =driver.findElements(By.xpath("//*[@id='Yearly_Statements']/li"));
    	
    	SoftAssert validation = new SoftAssert();
    	
    	for(int i = 0; i <yearlyStatement.size();i++) {
    		String line = yearlyStatement.get(i).getText();
    		
    		String actualYear = line.split("-")[0];
    		String actualBalance = line.split("=")[1].replaceAll("\\W", "");
    		
    		if(actualYear.equals(year)) {
    			
    			validation.assertNotEquals(actualBalance, amount);
    			
    		}
    		System.out.println("Expected Year: " + year + " | Actual Year: " + actualYear);
    		System.out.println("Expected Balance: " + amount + " | Actual Balance: " + actualBalance);
    		
    	}
        
    	System.out.println("Yearly Statement Negative Test case PASSED, since expected does not equal actual");
    	validation.assertAll();
        
    }

}
