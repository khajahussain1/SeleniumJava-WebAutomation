package com.web.WebDrivers;

public class BrowserManager {

    private static ThreadLocal<String> BROWSER = new ThreadLocal<>();

    public static void setBrowser(String browserName) {
        BROWSER.set(browserName);
    }

    public static String getBrowser() {
        return BROWSER.get();
    }
}
