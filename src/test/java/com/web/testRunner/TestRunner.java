package com.web.testRunner;


import com.web.Utilities.GlobalVariables;
import com.web.Utilities.TestContext;
import com.web.WebDrivers.BrowserManager;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.ITestContext;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.util.concurrent.ExecutionException;

@CucumberOptions(features = {"src/test/resources/features/"}, glue = {"com.web.stepDefinations", "Hooks"},
        plugin = {"pretty", "html:target/Cucumber_Reports/cucumber-htmlReports", "json:target/cucumber-reports/cucumber.json",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}, dryRun = false, monochrome = true,
         tags = "@Login_Smoke_Test")

public class TestRunner extends AbstractTestNGCucumberTests {

    /*@Parameters({"os","RemoteBrowser"})
    @BeforeClass
    public void setup(String os, String RemoteBrowser) {

        BrowserManager.setBrowser(RemoteBrowser);
        System.setProperty("os", os);

        System.out.println(Thread.currentThread().getName() + " : " + RemoteBrowser);
    }
*/

    @BeforeClass(alwaysRun = true)
    @Parameters({"os", "RemoteBrowser"})
    public void beforClass(@Optional("Mac") String os, String RemoteBrowser) throws Exception {
//        System.setProperty("os", os);
//        System.setProperty("RemoteBrowser", RemoteBrowser);
        //BrowserManager.setBrowser(RemoteBrowser);
        TestContext tc= new TestContext(RemoteBrowser);

//       System.out.println("os"+ os);
//       System.out.println("RemoteBrowser"+ RemoteBrowser);
//        GlobalVariables.browserNames=RemoteBrowser;
    }

    /*@BeforeClass(alwaysRun = true)
    public void setupBrowser(ITestContext context) {
        String os = context.getCurrentXmlTest().getParameter("os");
        String RemoteBrowser = context.getCurrentXmlTest().getParameter("RemoteBrowser");

        System.setProperty("os", os);
        System.setProperty("browser", RemoteBrowser);
    }*/


    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }

}
