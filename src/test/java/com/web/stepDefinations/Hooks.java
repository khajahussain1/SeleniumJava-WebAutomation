package com.web.stepDefinations;

import com.web.Utilities.GlobalVariables;
import com.web.Utilities.MyService;
import com.web.Utilities.MyTestResults;
import com.web.Utilities.TestContext;
import com.web.WebDrivers.BrowserManager;
import com.web.WebDrivers.CreateWebDriver;
import com.web.WebDrivers.WebDriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;

public class Hooks {

    private TestContext context;

    public Hooks(TestContext context) {
        this.context = context;
        System.out.println("Welcome to hyd");
        System.out.println("TestContext.getBrowser() --"+ TestContext.getBrowser());
    }

    @Before(order =0)
    public void beforeScenarioStart() throws Exception {
        //WebDriver driver = BrowserFactory.launchBrowser();
        System.out.println("Welcome to hyd");
        WebDriverManager.InitializeDriver(TestContext.getBrowser());

        //context.setDriver(driver);
//        System.out.println("TestContext.getBrowser() --"+ TestContext.getBrowser());
//        String browser = TestContext.getBrowser();
//        WebDriverManager.InitializeDriver(browser);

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

