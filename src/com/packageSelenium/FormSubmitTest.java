package com.packageSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FormSubmitTest {
    public static void main(String[] args) throws InterruptedException {

        // Step 1: Setup WebDriver
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Step 2: Open Demo Registration page
        driver.get("https://reqres.in/"); // demo page

        // Step 3: Click 'Register - Successful' to open form
        driver.findElement(By.linkText("Register - Successful")).click();

        // Step 4: Fill the form (simulates POST)
        driver.findElement(By.id("email")).sendKeys("eve.holt@reqres.in");
        driver.findElement(By.id("password")).sendKeys("pistol");

        // Step 5: Submit the form
        driver.findElement(By.xpath("//button[text()='Register']")).click();

        // Optional: wait 5 sec to see result
        Thread.sleep(5000);

        // Step 6: Close browser
        driver.quit();
    }
}
