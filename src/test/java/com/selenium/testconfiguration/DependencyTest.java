package com.selenium.testconfiguration;

import org.testng.annotations.Test;

public class DependencyTest {
    
    @Test
    public void loginTest()
    {
        System.out.println("Login Test Executed");

    }

    @Test(dependsOnMethods = {"loginTest"})
    public void dashBoardTest() {
        System.out.println("Dashboard Test Executed");
    }

    @Test (dependsOnMethods = {"dashBoardTest"})
    public void logoutTest()
    {
        System.out.println("Logout Test Executed");
    }

}
