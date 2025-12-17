package com.crm.Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pim {
	 @FindBy(xpath = "//span[text()='PIM']")
	    private WebElement pimModule;

	    @FindBy(xpath = "//a[text()='Add Employee']")
	    private WebElement addEmployee;

	    @FindBy(xpath = "//a[text()='Employee List']")
	    private WebElement employeeList;

	    @FindBy(name = "firstName")
	    private WebElement firstName;

	    @FindBy(name = "middleName")
	    private WebElement middleName;

	    @FindBy(name = "lastName")
	    private WebElement lastName;

	    @FindBy(xpath = "//button[@type='submit']")
	    private WebElement saveButton;

	    @FindBy(xpath = "//input[@placeholder='Type for hints...']")
	    private WebElement employeeName;

	    @FindBy(xpath = "//button[@type='submit']")
	    private WebElement searchButton;

	   public Pim(WebDriver driver) {
	        
	        PageFactory.initElements(driver, this);
	    }

	    public void clickPIM() {
	        pimModule.click();
	    }

	    public void clickAddEmployee() {
	        addEmployee.click();
	    }

	    public void addEmployeeDetails(String roko, String mi, String rcb) {
	        firstName.sendKeys(roko);
	        middleName.sendKeys(mi);
	        lastName.sendKeys(rcb);
	        saveButton.click();
	    }

	    public void clickEmployeeList() {
	        employeeList.click();
	    }

	    public void searchEmployee(String empName) {
	        employeeName.sendKeys(empName);
	        searchButton.click();
	    }

}
