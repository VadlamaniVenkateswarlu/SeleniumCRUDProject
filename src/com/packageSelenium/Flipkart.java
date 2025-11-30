package com.packageSelenium;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkart {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.flipkart.com/");
        driver.manage().window().maximize();

        // Close login popup if it appears
        try {
            WebElement closeBtn = driver.findElement(By.xpath("(//div[@class='KzDlHZ'])"));
            closeBtn.click();
        } catch (Exception e) {
            System.out.println("Login popup not found.");
        }

        // Search for product
        WebElement ser = driver.findElement(By.name("q"));
        ser.sendKeys("iphone 15 pro max");
        ser.submit();

      String str = driver.getWindowHandle();
        System.out.println(str);
        // Wait for results to load

        // Click on the first search result
        WebElement firstProduct = driver.findElement(By.xpath("(//div[@class='KzDlHZ'])"));
        firstProduct.click();
        
        String str1 = driver.getWindowHandle();
        System.out.println(str1);
        
        
        Set<String> allWindows=driver.getWindowHandles();
        
        for(String pages:allWindows) {
        	if (!pages.equals(str1)) {
                driver.switchTo().window(pages);
        	}
        	
        }
        
        System.out.println(driver.getTitle());  
        
      
    int   count   =driver.findElements(By.xpath("//li[@class='J+igdf']")).size();
    System.out.println(count );
    for (int i = 0; i < count; i++) {
        WebElement listItem = driver.findElements(By.xpath("//li[@class='J+igdf']")).get(i);
        System.out.println(listItem.getText());
    }
    
    driver.close();
    driver.switchTo().window(str);
    System.out.println("Back to parent window: " + driver.getTitle());
    }
    
}
