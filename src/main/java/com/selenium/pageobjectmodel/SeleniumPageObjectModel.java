package com.selenium.pageobjectmodel;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SeleniumPageObjectModel {
	
	//Java Constructor = to remove driver null
	//constructor name = same as Class
	//Constructor structure like method==> never use void or static word in constructor 
	public SeleniumPageObjectModel(WebDriver driver){
		//selenium code
		PageFactory.initElements(driver, this);
	}
	
	
	
	//Java encapsulation
		//variable private ()can not go out of the class
		//method public getter() & setter() or both
	//@FindBy = Selenium annotation
	
	//Login Page
	@FindBy(xpath="//*[@id='username']")
	private WebElement user;
	@FindBy(xpath="//*[@id='password']")
	private WebElement password;
	@FindBy(xpath="//*[@type='submit']")
	private WebElement login;
	
	//LogOut Page
	@FindBy(xpath="//*[@id='logoutButton']")
	private WebElement logOut;
	
	//Account Btn
	@FindBy(xpath="//*[@id='accountButton']")
	private WebElement accountBtn;
	
	//Account Table
	@FindBy(xpath="//table/tbody/tr")
	private List<WebElement> rows;
	
	
	public WebElement getUser() {
		return user;
	}
	public WebElement getPassword() {
		return password;
	}
	public WebElement getLogin() {
		return login;
	}
	public WebElement getLogOut() {
		return logOut;
	}
	public WebElement getAccountBtn() {
		return accountBtn;
	}
	public List<WebElement> getRows() {
		return rows;
	}
	


	

}
