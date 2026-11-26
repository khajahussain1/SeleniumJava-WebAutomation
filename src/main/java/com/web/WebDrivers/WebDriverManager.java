package com.web.WebDrivers;

import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;

import java.net.MalformedURLException;

import static com.web.ConfigReader.ConfigReader.ppty;

public class WebDriverManager {

    protected static ThreadLocal<WebDriver> TLDriver = new ThreadLocal<>();
    public static Scenario scenario;

    public static WebDriver InitializeDriver(String remoteBrowser) throws Exception {
        String executionType = ppty.getProperty("executionType");
        String LocalBrowserName = ppty.getProperty("LocalBrowserName");

        String os = System.getProperty("os");
        //String remoteBrowser = System.getProperty("RemoteBrowser");
        //String remoteBrowser = BrowserManager.getBrowser();

        if(executionType.toUpperCase().equalsIgnoreCase("LOCAL")) {
            return CreateWebDriver.CreateLocalWebDriver(LocalBrowserName);

        }
        if(executionType.toUpperCase().equalsIgnoreCase("REMOTE")) {
            return CreateWebDriver.CreateRemoteWebDriver(os, remoteBrowser);
        }

        throw new RuntimeException("Platform not supported");
    }

    public static WebDriver getDriver() {
        /*WebDriver driver = TLDriver.get();
        if (driver == null) {
            throw new RuntimeException("Driver not initialized");
        }*/
        return TLDriver.get();
    }

    public static void setDriver(WebDriver webDriver) {
        TLDriver.set(webDriver);
    }

    public static void quitDriver() {
        WebDriver driver = TLDriver.get();
        try {
            if (driver != null)
                driver.quit();
        } finally {
            TLDriver.remove();
        }
    }

}