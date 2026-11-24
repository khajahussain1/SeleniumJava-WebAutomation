package com.web.Pages;

import com.codoid.products.exception.FilloException;
import com.web.ConfigReader.FilloReader;
import com.web.Utilities.WaitUtils;
import io.cucumber.datatable.DataTable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.Map;

public class LoginPage {
    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    //Object Repository
    @FindBy(xpath="")
    private WebElement LoginPage_My_Account_button;

    @FindBy(xpath = "")
    private WebElement LoginPage_username_textbox;

    @FindBy(xpath = "")
    private WebElement LoginPage_password_textbox;

    @FindBy(xpath = "")
    private WebElement LoginPage_signin_button;

    public void  clickMyAccountButton() {
        LoginPage_My_Account_button.click();
    }

    public void enterUserName(String userName) {
        LoginPage_username_textbox.sendKeys(userName);
    }

    public void enterPassword(String password) {
        LoginPage_password_textbox.sendKeys(password);
    }
    public void clickLoginButton() {
        LoginPage_signin_button.click();
    }
    public boolean isLoginButtonPresent() {
        return LoginPage_signin_button.isDisplayed();
    }

    public void loginWithDataTable(DataTable dataTable) throws InterruptedException, FilloException {
        String username = FilloReader.readExcelValue("Login", "Username");
        String password = FilloReader.readExcelValue("Login", "password");

        WaitUtils.waitForElementClickable(LoginPage_My_Account_button);
        LoginPage_My_Account_button.click();

        for(Map<String,String> row:dataTable.asMaps())
        {
            //WaitUtils.waitVisibilityofElement(LoginPage_username_textbox);
            LoginPage_username_textbox.clear();
            LoginPage_username_textbox.sendKeys(row.get("username"));

            //WaitUtils.waitVisibilityofElement(LoginPage_password_textbox);
            LoginPage_password_textbox.clear();
            LoginPage_password_textbox.sendKeys(row.get("password"));

            WaitUtils.waitForElementClickable(LoginPage_signin_button);
            LoginPage_signin_button.click();

            //FilloReader.updateExcelValue();
        }
    }
}
