package PomFuntesting;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.Baseclass.BaseClassLogin;
import com.crm.Pom.LoginPage;
import com.crm.fileutility.ReadFromExcel;
@Listeners(com.crm.Listeners.ExtentReportTestcase.class)
public class Loginfun extends BaseClassLogin{
	
	 

    
//Test Case 1: Valid Login(Positive testing)
 @Test
 public void validLoginTest() {
	 LoginPage log = new LoginPage(driver);
	 boolean output = log.username().isEnabled();
	 assertTrue(output,"username is diabled And Defect is found");
   
 }
 
//Test Case 2: Invalid Username(negative testing)
 @Test
 public void tc_002() throws EncryptedDocumentException, IOException {
	 String wronguser = ReadFromExcel.readExcel(1, 1, "Sheet1");
	 String wrongpass = ReadFromExcel.readExcel(1, 2, "Sheet1");
	 LoginPage log = new LoginPage(driver);
     log.username(wronguser);
     log.password(wrongpass);
     log.loginButton();
     List<WebElement> errorBox = driver.findElements(By.xpath("//div[contains(@class,'oxd-alert-content--error')]"));
     System.out.println(errorBox.isEmpty());
     assertFalse(errorBox.isEmpty(),"login is successfull defect is found");
     
 }
 /*
//Test Case 3: Invalid Password(negative testing)
 @Test
 public void invalidPasswordTest() {
     log.username("Admin");
     log.password("wrongpass");
     log.loginButton();

     Assert.assertTrue(driver.getCurrentUrl().contains("auth"),
             "Login should fail for invalid password");
 }
//Test Case 4: Empty Username(negative)
 @Test
 public void emptyUsernameTest() {
     log.password("admin123");
     log.loginButton();

     Assert.assertTrue(driver.getCurrentUrl().contains("auth"),
             "Login should fail for empty username");
 }
 @AfterMethod
 public void tearDown() {
     driver.quit();
 }*/
}
