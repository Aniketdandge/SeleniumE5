package com.crm.Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Admin {
	@FindBy(xpath = "//span[text()='Admin']")
    private WebElement adminMenu;

    
    @FindBy(xpath = "//span[text()='User Management']")
    private WebElement userManagement;

    @FindBy(xpath = "//a[text()='Users']")
    private WebElement users;

    
    @FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
    private WebElement username;

    @FindBy(xpath = "(//div[@class='oxd-select-text oxd-select-text--active'])[1]")
    private WebElement userRoleDropdown;

    @FindBy(xpath = "//span[text()='Admin']")
    private WebElement userRoleAdmin;

    @FindBy(xpath = "(//div[@class='oxd-select-text oxd-select-text--active'])[2]")
    private WebElement statusDropdown;

    @FindBy(xpath = "//span[text()='Enabled']")
    private WebElement statusEnabled;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement searchButton;

   
    @FindBy(xpath = "//button[text()=' Add ']")
    private WebElement addButton;

    @FindBy(xpath = "//label[text()='User Role']/../following-sibling::div//div[@class='oxd-select-text']")
    private WebElement addUserRoleDropdown;

    @FindBy(xpath = "//span[text()='ESS']")
    private WebElement addUserRoleValue;

    @FindBy(xpath = "//input[@placeholder='Type for hints...']")
    private WebElement employeeName;

    @FindBy(xpath = "//label[text()='Status']/../following-sibling::div//div[@class='oxd-select-text']")
    private WebElement addStatusDropdown;

    @FindBy(xpath = "//span[text()='Enabled']")
    private WebElement addStatusValue;

    @FindBy(xpath = "(//input[@type='password'])[1]")
    private WebElement password;

    @FindBy(xpath = "(//input[@type='password'])[2]")
    private WebElement confirmPassword;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement saveButton;

   
    public Admin(WebDriver driver) {
       
        PageFactory.initElements(driver, this);
    }

    public void clickAdminMenu() {
        adminMenu.click();
    }

    public void clickUsers() {
        userManagement.click();
        users.click();
    }

    public void searchUser(String uname) {
        username.sendKeys(uname);
        userRoleDropdown.click();
        userRoleAdmin.click();
        statusDropdown.click();
        statusEnabled.click();
        searchButton.click();
    }

    public void clickAddUser() {
        addButton.click();
    }

    public void addNewUser(String rohit, String roko45, String cpwd) {
        addUserRoleDropdown.click();
        addUserRoleValue.click();
        employeeName.sendKeys(rohit);
        addStatusDropdown.click();
        addStatusValue.click();
        password.sendKeys(roko45);
        confirmPassword.sendKeys(cpwd);
        saveButton.click();
    }

}
