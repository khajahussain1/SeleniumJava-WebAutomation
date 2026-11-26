package com.web.Utilities;


import com.web.Pages.LoginPage;
import com.web.WebDrivers.WebDriverManager;
import org.openqa.selenium.WebDriver;

public class TestContext {

	private static String browser;
	private WebDriverManager webDriverManager = null;
	private LoginPage loginPage = null;
	private static WebDriver driver = WebDriverManager.getDriver();
	//public ScenarioContext scenarioContext;

	public TestContext(String browser) throws Exception {
        System.out.println("started TestContext");        
        System.gc();
		this.browser=browser;
		System.out.println("browser:"+browser);
//		WebDriverManager.InitializeDriver(browser);
		webDriverManager = new WebDriverManager();
		webDriverManager.InitializeDriver(browser);

		//pageObjectManager = new PageObjectManager(webDriverManager.getDriver());
		//scenarioContext = new ScenarioContext();
	}

	public static String getBrowser() {
		System.out.println("browser getBrowser:"+browser);
		return browser;

	}



	public static WebDriver getDriver() {
		return driver;
	}

	public void setDriver(WebDriver driver) {
		this.driver = driver;
	}
	public WebDriverManager getWebDriverManager() {

		System.out.println("started WebDriverManager object");
		return webDriverManager;
	}

	/*public LoginPage getloginPage() {
		System.out.println("started PageObjectManager object");
		return loginPage;
	}*/

	/*public ScenarioContext getScenarioContext() {
		
		return scenarioContext;
	}*/

}