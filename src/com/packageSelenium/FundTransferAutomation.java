package com.packageSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FundTransferAutomation {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        try {
            // 1. Open banking app
            driver.get("https://demo.guru99.com/V4/");  // Demo banking site
            driver.manage().window().maximize();

            // 2. Login
            driver.findElement(By.name("uid")).sendKeys("mngr123456");
            driver.findElement(By.name("password")).sendKeys("mypassword");
            driver.findElement(By.name("btnLogin")).click();

            // 3. Wait until home page is visible
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//marquee")));

            System.out.println("✅ Login successful");

            // 4. Navigate to Fund Transfer
            driver.findElement(By.linkText("Fund Transfer")).click();

            // 5. Fill fund transfer form
            driver.findElement(By.name("payersaccount")).sendKeys("123456");
            driver.findElement(By.name("payeeaccount")).sendKeys("654321");
            driver.findElement(By.name("ammount")).sendKeys("5000");
            driver.findElement(By.name("desc")).sendKeys("Test Transfer");

            // Submit
            driver.findElement(By.name("AccSubmit")).click();

            // 6. Verify transaction success
            String successMsg = driver.findElement(By.xpath("//p[@class='heading3']")).getText();
            if (successMsg.contains("Fund Transfer Details")) {
                System.out.println("✅ Fund transfer successful");
            } else {
                System.out.println("❌ Fund transfer failed");
            }

        } finally {
            // 7. Close browser
//            driver.quit();
        }
    }
}
