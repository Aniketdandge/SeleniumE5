package com.crm.Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Leave {
	 @FindBy(xpath = "//span[text()='Leave']")
	    private WebElement leaveMenu;
	 
	    @FindBy(xpath = "//a[text()='Apply']")
	    private WebElement applyLeave;

	    @FindBy(xpath = "//label[text()='Leave Type']/../following-sibling::div//div[@class='oxd-select-text']")
	    private WebElement leaveTypeDropdown;

	    @FindBy(xpath = "//div[@role='option']/span[text()='CAN - FMLA']")
	    private WebElement leaveTypeValue;

	    @FindBy(xpath = "(//input[@placeholder='yyyy-mm-dd'])[1]")
	    private WebElement fromDate;

	    @FindBy(xpath = "(//input[@placeholder='yyyy-mm-dd'])[2]")
	    private WebElement toDate;
	    @FindBy(xpath = "//textarea")
	    private WebElement comment;

	    @FindBy(xpath = "//button[@type='submit']")
	    private WebElement applyButton;

	    
	    public  Leave (WebDriver driver) {
	      PageFactory.initElements(driver, this);
	    }

	    public void clickLeaveMenu() {
	        leaveMenu.click();
	    }

	    public void clickApplyLeave() {
	        applyLeave.click();
	    }
	    public void selectLeaveType() {
	        leaveTypeDropdown.click();
	        leaveTypeValue.click();
	    }

	    public void selectFromDate(String from) {
	        fromDate.clear();
	        fromDate.sendKeys(from);
	    }

	    public void selectToDate(String to) {
	        toDate.clear();
	        toDate.sendKeys(to);
	    }

	    public void addComment(String text) {
	        comment.sendKeys(text);
	    }
	    public void clickApplyButton() {
	        applyButton.click();
	    }

}
