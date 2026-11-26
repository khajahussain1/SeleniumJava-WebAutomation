package com.web.WebDrivers;


import com.web.Utilities.CommanMethods;
import com.web.Utilities.GlobalVariables;
import com.web.Utilities.WaitUtils;
import org.openqa.selenium.*;
import io.github.bonigarcia.wdm.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;

import static com.web.ConfigReader.ConfigReader.ppty;
import static com.web.WebDrivers.WebDriverManager.*;

public class CreateWebDriver {

     public static WebDriver CreateLocalWebDriver(String LocalBrowserName) throws Exception {
         switch (LocalBrowserName.toUpperCase()){
             case "CHROME":
                 io.github.bonigarcia.wdm.WebDriverManager.chromedriver().setup();
                 ChromeOptions handlingSSl = new ChromeOptions();
                 handlingSSl.setAcceptInsecureCerts(true);

//                 handlingSSl.addArguments("--incognito");
//                 DesiredCapabilities caps = DesiredCapabilities.chrome();
//                 caps.setCapability(ChromeOptions.CAPABILITY, handlingSSl);

                 TLDriver.set(new ChromeDriver());
                 break;

             case "FIREFOX":
                 io.github.bonigarcia.wdm.WebDriverManager.firefoxdriver().setup();
                 TLDriver.set(new FirefoxDriver());
                 break;

             case "EDGE":
                 io.github.bonigarcia.wdm.WebDriverManager.edgedriver().setup();
                 TLDriver.set(new EdgeDriver());
                 break;

             default:
                 throw new Exception("Driver"+LocalBrowserName+"Not Defined");
         }
         CommanMethods.maximiseWindow();
         CommanMethods.loadBaseURL();
         WaitUtils.setUpImplicitWat();
         return getDriver();
     }

    public static WebDriver CreateRemoteWebDriver(String os, String remoteBrowser) throws MalformedURLException {

        MutableCapabilities  options = new MutableCapabilities();
        //MutableCapabilities  options = null;
        //os
        switch (os.trim().toLowerCase()) {

            case "windows":
                options.setCapability("platformName","Windows");
                break;

            case "linux":
                options.setCapability("platformName","Linux");
                break;

            case "mac":
                options.setCapability("platformName","Mac");
                break;

            default:
                throw new RuntimeException(
                        "Unsupported OS : " + os);
        }
        /*if(os.trim().equalsIgnoreCase("windows"))
        {
            options.setCapability("platformName","Windows");
        }else if(os.equalsIgnoreCase("linux"))
        {
            options.setCapability("platformName","Linux");
        }else if(os.equalsIgnoreCase("mac"))
        {
            options.setCapability("platformName","Mac");
        }else{
            System.out.println("Unsupported Operating System");
            //return;
        }*/
        System.out.println("RemoteBrowser = " + remoteBrowser);

        switch (remoteBrowser.trim().toLowerCase())
        {
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--start-maximized");
                options = chromeOptions;
                break;
//                options=new ChromeOptions();
//                break;

            case "firefox":
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                options = firefoxOptions;
                break;
//                options=new FirefoxOptions();
//                break;

            case  "edge":
                EdgeOptions edgeOptions = new EdgeOptions();
                options = edgeOptions;
                break;
//                options=new EdgeOptions();
//                break;

            default:
                throw new IllegalArgumentException("Unsupported Browser: " + remoteBrowser);
        }
        System.out.println("Thread ID : " + Thread.currentThread().getId() + " Browser : " + remoteBrowser);
            //TLDriver.set(new RemoteWebDriver(new URL(ppty.getProperty("hubUrl")), options));
           setDriver(new RemoteWebDriver(new URL(ppty.getProperty("hubUrl")), options));
            CommanMethods.maximiseWindow();
            CommanMethods.loadBaseURL();
            WaitUtils.setUpImplicitWat();
        return getDriver();
    }
}
