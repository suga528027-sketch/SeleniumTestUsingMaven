
package com.selenium.parallelexecution;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParallelBrowserTest {

    @Test
    @Parameters({"browser", "url"})
    public void openBrowser(String browser, String url) {

        WebDriver driver = null;

        try {

            // 1. Launch the requested browser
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

            WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(20)
            );

            // 2. Open Google
            driver.get("https://www.google.com");

            System.out.println(browser + ": Google opened");

            // 3. Navigate to YouTube
            driver.get("https://www.youtube.com");

            System.out.println(browser + ": YouTube opened");

            // 4. Search for Selenium tutorial
            WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.name("search_query")
                )
            );

            searchBox.sendKeys("Selenium tutorial for beginners");
            searchBox.submit();

            System.out.println(browser + ": Searching video");

            // 5. Wait for first video result
            By firstVideo = By.cssSelector(
                "ytd-video-renderer a#video-title"
            );

            WebElement video = wait.until(
                ExpectedConditions.elementToBeClickable(firstVideo)
            );

            // Capture video title before clicking
            String videoTitle = video.getAttribute("title");

            System.out.println(
                browser + ": First video - " + videoTitle
            );

            // 6. Click the first video
            video.click();

            // 7. Confirm the player is visible; the video element itself
            // is not a user-interactable playback control.
            WebElement videoPlayer = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("#movie_player")
                )
            );
            Assert.assertTrue(videoPlayer.isDisplayed(),
                    "The YouTube video player should be visible.");

            System.out.println(
                browser + ": Video page opened - " + driver.getTitle()
            );

        } catch (Exception e) {

            System.out.println(
                browser + ": Test failed - " + e.getMessage()
            );

            throw new RuntimeException(e);

        } finally {

            // 8. Close browser even if the test fails
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
