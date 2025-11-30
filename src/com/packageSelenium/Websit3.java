package com.packageSelenium;

 import org.openqa.selenium.By;
 import org.openqa.selenium.WebDriver;
 import org.openqa.selenium.WebElement;
 import org.openqa.selenium.edge.EdgeDriver;
 import java.util.List;

 public class  Websit3  {

     public static void main(String[] args) throws InterruptedException {

         WebDriver driver = new EdgeDriver();
         driver.get("https://www.saucedemo.com/");
         driver.manage().window().maximize();

         // 1. By.id
         driver.findElement(By.id("user-name")).sendKeys("standard_user");

         // 2. By.name
         driver.findElement(By.name("password")).sendKeys("secret_sauce");
         Thread.sleep(1000);

         // 3. By.className
         WebElement loginBtnByClass = driver.findElement(By.className("submit-button"));
         loginBtnByClass.click();
         Thread.sleep(2000);

         // Now on products page ------------------------

         // 4. By.tagName → Find all buttons
         List<WebElement> allButtons = driver.findElements(By.tagName("button"));
         System.out.println("Total Buttons: " + allButtons.size());

         // 5. By.linkText → (Swag Labs footer link)
         WebElement twitterLink = driver.findElement(By.linkText("Twitter"));
         System.out.println("Twitter link text: " + twitterLink.getText());

         // 6. By.partialLinkText → (find link by partial text)
         WebElement faceLink = driver.findElement(By.partialLinkText("Face"));
         System.out.println("Partial Link Text found: " + faceLink.getText());

         // 7. By.cssSelector → Add first item to cart
         driver.findElement(By.cssSelector("button.btn_inventory")).click();
         Thread.sleep(1000);

         // 8. By.xpath → Click on shopping cart
         driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
         Thread.sleep(2000);

         // Close browser
         driver.quit();
     }
 }
