package com.example;

import java.time.Duration;

import org.junit.After;
import static org.junit.Assert.assertEquals;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SumWebTest {

    private WebDriver driver;

    @Before
    public void setUp() {
        // Set the path to ChromeDriver executable
        System.setProperty("webdriver.chrome.driver", "C:\\drivers\\chromedriver.exe");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");                 // Run in headless mode
        options.addArguments("--allow-file-access-from-files");  // Allow local file access
        options.addArguments("--disable-gpu");               // Optional, for CI stability
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");     // Optional: set window size

        driver = new ChromeDriver(options);
    }

    @Test
    public void testSum() {
        // Use file:// URL to load your local HTML file
        String url = "file:///C:/Users/ritia/OneDrive/Desktop/SeleniumWebSumTest/src/test/resources/sum.html";
        driver.get(url);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("num1")));

        WebElement num1 = driver.findElement(By.id("num1"));
        WebElement num2 = driver.findElement(By.id("num2"));
        WebElement calcBtn = driver.findElement(By.id("calcBtn"));
        WebElement result = driver.findElement(By.id("result"));

        num1.sendKeys("10");
        num2.sendKeys("20");
        calcBtn.click();

        // Wait until the result text becomes the expected value
        wait.until(ExpectedConditions.textToBe(By.id("result"), "Sum = 30"));

        String output = result.getText().trim();
        System.out.println("Output: " + output);
        assertEquals("Sum = 30", output);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
