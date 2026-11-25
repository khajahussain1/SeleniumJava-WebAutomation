package com.web.testRunner;


import com.web.WebDrivers.BrowserManager;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.ITestContext;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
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
    @Parameters({"os", "RemoteBrowser"})
    @BeforeClass(alwaysRun = true)
    public void beforClass(String os, String RemoteBrowser) throws InterruptedException, ExecutionException
    {
        System.setProperty("os", os);
        System.setProperty("RemoteBrowser", RemoteBrowser);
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
