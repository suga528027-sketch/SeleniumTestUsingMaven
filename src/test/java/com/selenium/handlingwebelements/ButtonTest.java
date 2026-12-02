
package com.selenium.handlingwebelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ButtonTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
    }
    
    @Test
    public void buttonTest() {

        WebElement addButton = driver.findElement(
            By.xpath("//*[@id=\"content\"]/div/button")
        );

        Assert.assertTrue(addButton.isDisplayed());
        Assert.assertTrue(addButton.isEnabled());

        addButton.click();

        WebElement deleteButton = driver.findElement(
            By.xpath("//*[@id=\"elements\"]/button")
        );

        Assert.assertTrue(deleteButton.isDisplayed());

        System.out.println("Button test passed");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
