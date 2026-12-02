
package com.selenium.reporting;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ReportingTest {

    @Test
    public void loginTest() {
        System.out.println("Login test executed");
        Assert.assertTrue(true);
    }

    @Test
    public void searchTest() {
        System.out.println("Search test executed");
        Assert.assertEquals("Selenium", "Selenium");
    }

    @Test
    public void paymentTest() {
        System.out.println("Payment test executed");
        Assert.assertTrue(false, "Payment test failed");
    }
}
