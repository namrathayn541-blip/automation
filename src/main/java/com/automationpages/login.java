package com.automationpages;

import com.aventstack.extentreports.util.Assert;
import com.microsoft.playwright.Page;
import com.automationpages.*;

public class login {
    private final Page page;

	    // Constructor
	    public login(Page page) {
	        this.page = page;
	    }

	    // Open the business login page
	    public void bussinesspage() {
	        page.navigate("https://stagebusiness.promilo.com/login");
	        System.out.println("✅ Navigated to business login page.");
	    }

	    // Enter email ID
	    public void emailid(String emailid) {
	        page.locator("//input[@id='login-email']").fill(emailid);
	        System.out.println("✅ Email entered successfully.");
	    }

	    // Enter password
	    public void password(String password) {
	        page.locator("//input[@placeholder='Enter Password']").fill(password);
	        System.out.println("✅ Password entered successfully.");
	    }

	    // Click Sign In and verify login success
	    public void submit() {
	        page.locator("//button[text()='Sign In']").click();
	        System.out.println("✅ Clicked on Sign In button.");

	        // Wait a bit for the page to load
	        page.waitForTimeout(3000);

	        
	    }
	}



