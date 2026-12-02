package com.selenium.handlingwebelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TextBoxTest {
    
    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/login");
    }

    @Test 
    public void textBoxTest() {
        
        WebElement username = driver.findElement(By.id("username"));
        
        Assert.assertTrue(username.isDisplayed() , "Username text box is not displayed");
        Assert.assertTrue(username.isEnabled() , "Username text box is not enabled");

        username.sendKeys("tomsmith");
        
        String enteredValue = username.getAttribute("value");

        Assert.assertEquals(enteredValue, "tomsmith");

        username.clear();

        Assert.assertEquals(username.getAttribute("value"), "");

        System.out.println("Text box test passed");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

}