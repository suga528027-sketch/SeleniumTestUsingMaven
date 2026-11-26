
package com.selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParallelBrowserTest {

    WebDriver driver;

    @Test
    @Parameters("browser")
    public void openBrowser(String browser) {

        if (browser.equalsIgnoreCase("chrome")) {

            driver = new ChromeDriver();

        } else if (browser.equalsIgnoreCase("edge")) {

            driver = new EdgeDriver();

        } else {

            throw new IllegalArgumentException(
                "Invalid browser: " + browser
            );
        }

        driver.manage().window().maximize();

        driver.get("https://www.selenium.dev/");

        System.out.println(
            "Browser: " + browser +
            " | Title: " + driver.getTitle()
        );

        driver.quit();
    }
}
