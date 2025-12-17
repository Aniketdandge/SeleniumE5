package PomFuntesting;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


import com.crm.Pom.Dashboard;
import com.crm.Pom.LoginPage;

public class Dashboardfun {
	 WebDriver driver ;
	 LoginPage log ;
	 Dashboard dashboard;
@BeforeMethod
public void main() throws InterruptedException {
	    driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		 log = new LoginPage(driver);
		 
		 log.username("Admin");
	     log.password("admin123");
	     log.loginButton();
		 
		 dashboard = new Dashboard(driver);
	
}
@Test 
public void verifyDashboard() {
	Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"),
            "Dashboard page is not loaded");
}

}
