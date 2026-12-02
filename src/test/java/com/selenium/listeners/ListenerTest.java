package com.selenium.listeners;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(MyTestListener.class)
public class ListenerTest {

    @Test(priority = 1)
    public void loginTest() {
        System.out.println("Executing Login Test");
        Assert.assertTrue(true);
    }

    @Test(priority = 2)
    public void dashboardTest() {
        System.out.println("Executing Dashboard Test");
        Assert.assertTrue(false, "Intentional failure for testing listener");
    }

    @Test(priority = 3, dependsOnMethods = { "dashboardTest"})
    public void profileTest() {
        System.out.println("Executing Profile Test");
        Assert.assertTrue(true);
    }
}