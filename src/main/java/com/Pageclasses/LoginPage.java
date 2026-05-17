package com.Pageclasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	LoginPage(WebDriver driver){
		driver =this.driver;
		PageFactory.initElements(driver, this);
		
		
	}
	
	@FindBy(xpath="")
	WebElement username;
	@FindBy(xpath="")
	WebElement pass;
	@FindBy(xpath="")
	WebElement login;
	@FindBy(xpath="")
	WebElement title;
	
	


}
