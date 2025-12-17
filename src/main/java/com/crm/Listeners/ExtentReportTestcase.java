package com.crm.Listeners;

import java.io.File;
import java.io.IOException;
import java.io.ObjectInputFilter.Status;
import java.time.LocalDateTime;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import com.crm.Baseclass.BaseClassLogin;


public class ExtentReportTestcase extends BaseClassLogin implements ITestListener {
	public static ExtentSparkReporter spark = null;
	public static ExtentReports report = null;
	public static ExtentTest test = null;
	
	@Override
	public void onTestStart(ITestResult result) {
		String name = result.getMethod().getMethodName();
		Reporter.log(name+"is onTestStart", true);
		//createtestcase and attach details
		test = report.createTest(name);
	}
	
	@Override
	public void onTestSuccess(ITestResult result) {
		String name = result.getMethod().getMethodName();
		test.log(com.aventstack.extentreports.Status.PASS,name+"is pass");
	}
	
	@Override
	public void onTestFailure(ITestResult result) {
		String date = LocalDateTime.now().toString().replace(':', '-');
		String name = result.getMethod().getMethodName();
		String DynamicName = date+name;
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		Reporter.log(name+"is onTestFailure",true);
		TakesScreenshot ts = (TakesScreenshot) driver;
		//File  from = ts.getScreenshotAs(OutputType.FILE);
		//File to = new File(".\\src\\test\\resources\\Screenshot\\"+DynamicName+".png");
		String from = ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(from);
		test.log(com.aventstack.extentreports.Status.FAIL, "test is fail");
		
	}
	@Override
	public void onTestSkipped(ITestResult result) {
		String name = result.getMethod().getMethodName();
		Reporter.log(name+"is ontestskipped",true);
	}
	
	@Override
	public void onStart(ITestContext context) {
		Reporter.log("onStart",true);
		spark = new ExtentSparkReporter(".\\src\\test\\resources\\ReportExtent\\Extentreport.html");
		
		//configure
		spark.config().setDocumentTitle("orangeHRM");
		spark.config().setDocumentTitle("Aniket");
		spark.config().setTheme(Theme.DARK);
		
		//ExtentReport
		report =new ExtentReports();
		
		//set system configuration
		report.setSystemInfo("System Brand","HP Victus");
		report.setSystemInfo("OS", "Windows 11");
		report.setSystemInfo("Browser", "Chrome-111");
		
		//attach spark to report
		report.attachReporter(spark);
	}
	
	@Override
	public void onFinish(ITestContext context) {
		Reporter.log("Onfinish",true);
		report.flush();
	}
	

}
