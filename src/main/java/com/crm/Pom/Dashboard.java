package com.crm.Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Dashboard {
	@FindBy(xpath = "//span[text()='Dashboard']")
    private WebElement dashboardMenu;

    @FindBy(xpath = "//p[text()='Time at Work']")
    private WebElement timeAtWorkWidget;

    @FindBy(xpath = "//p[text()='My Actions']")
    private WebElement myActionsWidget;

    @FindBy(xpath = "//p[text()='Quick Launch']")
    private WebElement quickLaunchWidget;

    @FindBy(xpath = "//p[text()='Buzz Latest Posts']")
    private WebElement buzzLatestPostsWidget;

    @FindBy(xpath = "//p[text()='Employees on Leave Today']")
    private WebElement employeesOnLeaveWidget;

    
    @FindBy(xpath = "//button[.//span[text()='Assign Leave']]")
    private WebElement assignLeaveBtn;

    @FindBy(xpath = "//button[.//span[text()='Leave List']]")
    private WebElement leaveListBtn;

    @FindBy(xpath = "//button[.//span[text()='Timesheets']]")
    private WebElement timesheetsBtn;

  
    public Dashboard(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void clickDashboardMenu() {
        dashboardMenu.click();
    }

    public boolean isTimeAtWorkDisplayed() {
        return timeAtWorkWidget.isDisplayed();
    }

    public boolean isMyActionsDisplayed() {
        return myActionsWidget.isDisplayed();
    }

    public boolean isQuickLaunchDisplayed() {
        return quickLaunchWidget.isDisplayed();
    }

    public boolean isEmployeesOnLeaveDisplayed() {
        return employeesOnLeaveWidget.isDisplayed();
    }

    public void clickAssignLeave() {
        assignLeaveBtn.click();
    }

    public void clickLeaveList() {
        leaveListBtn.click();
    }

    public void clickTimesheets() {
        timesheetsBtn.click();
    }

}
