package com.crm.Baseclass;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.crm.fileutility.ReadFile;



public class BaseClassLogin {
public static WebDriver driver = null;

	@BeforeMethod
	public void precondition() throws IOException {
		String browser = ReadFile.propertiesFile("browser");
		String url = ReadFile.propertiesFile("url");
		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
			
		} else if(browser.equalsIgnoreCase("firefox")){
			driver = new FirefoxDriver();

		}else if(browser.equalsIgnoreCase("ege")) {
			driver = new EdgeDriver();
		}
		else {
			driver = new ChromeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
	}
//	@BeforeMethod
//	public void login() throws IOException {
//		String username = ReadFile.propertiesFile("username");
//		String password = ReadFile.propertiesFile("password");
//		
//		WebElement usernameTextField = driver.findElement(By.name("username"));
//		usernameTextField.sendKeys(username);
//		WebElement passwordTextFild = driver.findElement(By.name("password"));
//		passwordTextFild.sendKeys(password);
//	    driver.findElement(By.cssSelector("button[type='submit']")).click();
//	}
//	
	
	
	@AfterMethod
	public void postCondition() {
		driver.quit();

	}
}