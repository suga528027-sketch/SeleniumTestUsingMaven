package com.selenium.datadriventesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderTest {
    
    WebDriver driver;

    @DataProvider (name = "loginData" , parallel = true)
    public Object[][] getData() {
        return new Object[][] {
            {"user1", "password1"},
            {"user2", "password2"},
            {"user3", "password3"}
        };
    }

    @Test (dataProvider = "loginData")
    public void loginTest(String username, String password) {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://example.com/login");

        System.out.println("Login Test Executed:");
        System.out.println("Username: " + username); 
        System.out.println("Password: " + password); 
        System.out.println("-----------------------------"); 
    }


    @AfterMethod 
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
