package com.automationscripts;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class simpleclass {



    public static void main(String[] args) {

        // Start Playwright
        Playwright playwright = Playwright.create();

        // Launch browser
        Browser browser = playwright.chromium()
                .launch(new BrowserType.LaunchOptions().setHeadless(false));

        // Create new page
        Page page = browser.newPage();

        // Open website
        page.navigate("https://stagebusiness.promilo.com/login");

        // Enter Email
        page.locator("//input[@id='login-email']")
                .fill("manju89@yopmail.com");

        // Enter Password
        page.locator("//input[@placeholder='Enter Password']")
                .fill("Abcd12345");

        // Click Sign In
        page.locator("//button[text()='Sign In']")
                .click();

        // Wait 5 seconds to see result
        page.waitForTimeout(5000);

        System.out.println("Login Completed Successfully ✅");

        // Close browser
        browser.close();
        playwright.close();
    }
}




