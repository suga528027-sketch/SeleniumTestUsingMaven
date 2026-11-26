package com.selenium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BrowserFunctionalityTest {
    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void verifyCheckboxSelectionAndDeselection() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/checkboxes");

        Thread.sleep(3000);
        
        
        List<WebElement> checkboxes = driver.findElements(
                By.cssSelector("input[type='checkbox']"));
        Assert.assertEquals(checkboxes.size(), 2, "The page should have two checkboxes.");

        WebElement firstCheckbox = checkboxes.get(0);
        WebElement secondCheckbox = checkboxes.get(1);

        System.out.printf("Initial checkbox states: first=%s, second=%s%n",
                firstCheckbox.isSelected(), secondCheckbox.isSelected());

        if (!firstCheckbox.isSelected()) {
            firstCheckbox.click();
        }
        Assert.assertTrue(firstCheckbox.isSelected(), "The first checkbox should be selected.");

        if (secondCheckbox.isSelected()) {
            secondCheckbox.click();
        }
        Assert.assertFalse(secondCheckbox.isSelected(), "The second checkbox should be deselected.");

        System.out.println("Checkbox test passed: first selected, second deselected.");
    }

    @Test
    public void verifyDropdownOptionsAndSelection() {
        driver.get("https://the-internet.herokuapp.com/dropdown");

        WebElement dropdownElement = driver.findElement(By.cssSelector("select#dropdown"));
        Select dropdown = new Select(dropdownElement);

        List<String> actualOptionTexts = new ArrayList<>();
        for (WebElement option : dropdown.getOptions()) {
            actualOptionTexts.add(option.getText());
        }
        List<String> expectedOptionTexts = Arrays.asList(
                "Please select an option", "Option 1", "Option 2");
        Assert.assertEquals(actualOptionTexts, expectedOptionTexts,
                "The dropdown should contain the placeholder and both options.");
        System.out.println("Available dropdown options: " + actualOptionTexts);

        dropdown.selectByVisibleText("Option 1");
        Assert.assertEquals(dropdown.getFirstSelectedOption().getText(), "Option 1",
                "Option 1 should be selected.");
        System.out.println("Dropdown test selected: Option 1.");

        dropdown.selectByVisibleText("Option 2");
        Assert.assertEquals(dropdown.getFirstSelectedOption().getText(), "Option 2",
                "Option 2 should be selected.");
        System.out.println("Dropdown test selected: Option 2.");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
