package com.automationscripts;

import org.testng.annotations.Test;

import com.automationpages.businesspage;
import com.automationpages.login;

public class internship extends businesspage {

     @Test
    public void testInternshipcampaign() throws InterruptedException {
        


        login login = new login(page);  // ✅ now page is not null
        login.emailid("manju89@yopmail.com");
        login.password("Abcd12345");
    }

        // Enter password
        login.password("Abcd12345");

        // Click on submit button to log in
        login.submit();
    }
}
