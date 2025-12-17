package com.crm.Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    @FindBy(name = "username")
    private WebElement username;

    @FindBy(name = "password")
    private WebElement password;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginButton;
    
    public LoginPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
    public WebElement username() {
		return username;
		}
    
    public void username(String data) {
    	username.sendKeys(data);
    }	
    
    public void password(String data) {
    	password.sendKeys(data);
    	 
    }
    public void loginButton() {
    	loginButton.click();
    }
    

}
