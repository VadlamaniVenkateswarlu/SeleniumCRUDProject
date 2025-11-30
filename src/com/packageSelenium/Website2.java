package com.packageSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Website2 {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new EdgeDriver();
        driver.get("https://easycom.quickeselling.com/");

        driver.manage().window().maximize();

        Thread.sleep(2000);

        // Add to Cart
        WebElement cartBtn = driver.findElement(By.xpath("//*[@id=\"tt-pageContent\"]/div[4]/div/div[2]/div/div/div/div/div/div[6]/div/div[1]/a[3]/span/img"));
        cartBtn.click();
        Thread.sleep(1000);
        
        
        driver.findElement(By.id("addCart")).click();
        Thread.sleep(1000);

        
        driver.navigate().back();

        // Open Cart Dropdown
        WebElement cartDropdownBtn = driver.findElement(By.xpath("//*[@id=\"tt-pageContent\"]/div[5]/div/div[2]/div/div/div/div/div/div[8]/div/div[1]/a[3]/span[2]/img"));
        cartDropdownBtn.click();
        Thread.sleep(1000);
        

        driver.findElement(By.id("addCart")).click();
        Thread.sleep(1000);

        
        driver.navigate().back();
        
        


        // View Cart
        WebElement viewCart = driver.findElement(By.xpath("//*[@id=\"outer_cart\"]/button"));
        viewCart.click();
        Thread.sleep(1000);
        

        // Proceed to Checkout
        WebElement proceedToCheckoutBtn = driver.findElement(By.xpath("//*[@id=\"outer_cart\"]/div/div[3]/div/div/div[3]/div/a[1]"));
        proceedToCheckoutBtn.click();
        Thread.sleep(5000);
        
        
        WebElement pro = driver.findElement(
        	    By.cssSelector("a.check_out.btn.btn-lg.cart-btn-new")
        	);
        	pro.click();

        Thread.sleep(5000);


        System.out.println("✅ Cart flow completed successfully");

        driver.quit();
    }
}
