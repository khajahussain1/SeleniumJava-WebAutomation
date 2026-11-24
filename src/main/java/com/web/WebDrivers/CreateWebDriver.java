package com.web.WebDrivers;


import org.openqa.selenium.*;
import io.github.bonigarcia.wdm.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import static com.web.WebDrivers.WebDriverManager.TLDriver;

public class CreateWebDriver {

     public static WebDriver CreateLocalWebDriver(String browserName){
         switch (browserName.toUpperCase()){
             case "CHROME":
                 io.github.bonigarcia.wdm.WebDriverManager.chromedriver().setup();

                 TLDriver.set(new ChromeDriver());
                 break;
                 case "FIREFOX":
                     io.github.bonigarcia.wdm.WebDriverManager.firefoxdriver().setup();
                     TLDriver.set(new FirefoxDriver());
                     break;

                         case "EDGE":
                             io.github.bonigarcia.wdm.WebDriverManager.edgedriver().setup();
                         break;

                         default:
                             throw new RuntimeException();




         }
         return null;
     }

    public static WebDriver CreateRemoteWebDriver(String os, String browser) {
        return null;
    }
}
