package com.automationpages;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class businesspage {

    protected Playwright playwright;
     protected Browser browser;
    protected Page page;

public void setup() {
    playwright = Playwright.create();
    browser = playwright.chromium()
            .launch(new BrowserType.LaunchOptions().setHeadless(false));
    page = browser.newPage();
    page.navigate("https://stagebusiness.promilo.com/login");
}

public void tearDown() {
    browser.close();
    playwright.close();
}

	    }


