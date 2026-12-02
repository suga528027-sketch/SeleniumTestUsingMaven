
package com.selenium.logging;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SeleniumLoggingTest {

    private static final Logger logger =
            LogManager.getLogger(SeleniumLoggingTest.class);

    @Test
    public void loginTest() {

        WebDriver driver = null;

        try {
            logger.info("Login test started");

            // Step 1: Launch browser
            driver = new ChromeDriver();
            driver.manage().window().maximize();

            logger.info("Chrome browser launched");

            // Step 2: Create explicit wait
            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(10));

            // Step 3: Open login page
            driver.get("https://the-internet.herokuapp.com/login");

            logger.info("Login page opened");

            // Step 4: Enter username
            WebElement username = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("username")
                    )
            );

            username.sendKeys("tomsmith");

            logger.info("Username entered");

            // Step 5: Enter password
            WebElement password = driver.findElement(By.id("password"));

            password.sendKeys("SuperSecretPassword!");

            logger.info("Password entered");

            // Step 6: Click login button
            driver.findElement(
                    By.cssSelector("button[type='submit']")
            ).click();

            logger.info("Login button clicked");

            // Step 7: Wait for success message
            WebElement successMessage = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("flash")
                    )
            );

            String message = successMessage.getText();

            logger.info("Login response: {}", message);

            // Step 8: Verify login result
            Assert.assertTrue(
                    message.contains("You logged into a secure area!"),
                    "Login verification failed"
            );

            logger.info("Login successful");

        } catch (Throwable t) {

            logger.error("Login test failed", t);

            throw t;

        } finally {

            // Step 9: Close browser
            if (driver != null) {
                driver.quit();
                logger.info("Browser closed");
            }
        }
    }
}
