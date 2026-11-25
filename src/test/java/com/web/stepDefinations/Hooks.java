package com.web.stepDefinations;

import com.web.Utilities.GlobalVariables;
import com.web.Utilities.MyService;
import com.web.Utilities.MyTestResults;
import com.web.WebDrivers.CreateWebDriver;
import com.web.WebDrivers.WebDriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;

import java.net.MalformedURLException;

public class Hooks {
//    public static TreeMap<String,String> map = null;
//    public static Logger logger = Logger.getLogger(Hooks.class);
//
//    @Before
//    public static void SetUp(Scenario s)
//    {
//        logger.info("Test case name : "+s.getName());
//    }

    @Before(order =0)
    public void beforeScenarioStart() throws Exception {
        //String platform = ppty.getProperty("PLATFORM");
        WebDriver driver = WebDriverManager.InitializeDriver();
        WebDriverManager.setDriver(driver);
//        AppiumDriver driver = AppiumDriverManager.InitializeDriver();
//        AppiumDriverManager.setDriver(driver);
    }

//    @Before(order =1)
//    public void beforeScenario() throws InterruptedException {
////        Comman_Methods.actionInit();
////        WaitUtils.webDriverWaitInit();
////        Comman_Methods.javascriptInit();
//    }

//    @After(order =0)
//    public void afterScenarioFinished() throws InterruptedException {
//        logger.info("_________End of the Scenario ___________");
//    }

    /*@After(order =1)
    public void afterScenario(Scenario scenario) throws InterruptedException {
        if(getDriver()!=null)
        {
            if(scenario.isFailed()){

                String TestCaseName = scenario.getName();
                scenario.log("Current page url is "+getDriver().getCurrentUrl());
                scenario.log(TestCaseName+" is failed "+scenario.isFailed());
                scenario.attach(embedScreenshot(), "image/png", TestCaseName);
                File currentDir = new File(System.getProperty("user.dir")+"/target/Cucumberreports/Screenshots/");
                map = new TreeMap<String, String>();

            }
            logger.info("Test case completed");
        }
        getInstance().flush(0);
        WaitUtils.standedWait(5);
    }*/

    @After
    public static void afterScenario(Scenario ss){
        GlobalVariables.ScenarioName = ss.getName();
        if(ss.isFailed()){
            MyTestResults.takescreenshot();

        }
        MyService.getInstance().flush(0);
        //WebDriverManager.quitDriver();

    }

}

