package com.web.WebDrivers;


import com.web.Utilities.CommanMethods;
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
import static com.web.WebDrivers.WebDriverManager.TLDriver;
import static com.web.WebDrivers.WebDriverManager.getDriver;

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
        //os
        if(os.equalsIgnoreCase("windows"))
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
        }
        System.out.println("RemoteBrowser = " + remoteBrowser);

        switch (remoteBrowser.toLowerCase())
        {
            case "chrome":
                options=new ChromeOptions();
                break;

            case "firefox":
                options=new FirefoxOptions();
                break;

            case  "edge":
                options=new EdgeOptions();
                break;

            default:
                System.out.println("Unsupported Operating System");
        }
            TLDriver.set(new RemoteWebDriver(new URL(ppty.getProperty("hubUrl")), options));
            CommanMethods.maximiseWindow();
            CommanMethods.loadBaseURL();
            WaitUtils.setUpImplicitWat();
        return getDriver();
    }
}
