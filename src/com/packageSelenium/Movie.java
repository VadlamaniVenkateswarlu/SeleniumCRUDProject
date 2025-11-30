package com.packageSelenium;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class Movie {

    public static void main(String[] args) throws InterruptedException {

        // Launch Edge browser
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();

        // Open Google
        driver.get("https://www.flipkart.com/");

        // Create Actions class
        Actions act = new Actions(driver);

        // Locate search box
        WebElement searchBox = driver.findElement(By.name("q"));

        // Move mouse to the search box
        act.moveToElement(searchBox).perform();

        // Type "What is a computer"
        searchBox.sendKeys("iphone 15 pro max");

        // Press ENTER
        searchBox.submit();


        System.out.println("Search performed successfully!");

    }
}
