package com.packageSelenium;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Drop {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://jqueryui.com/droppable/");
        driver.manage().window().maximize();

       driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='demo-frame']")));
       

      WebElement sou =driver.findElement(By.id("draggable"));
      Thread.sleep(5000);

      WebElement    des =driver.findElement(By.id("droppable"));
          Actions act=new Actions(driver);

          Thread.sleep(5000);
             act.dragAndDrop(sou, des).build().perform();
                
             String   str =des.getText();
             
             System.out.println("Result after dropping:" + str );
             
      
       
    }
}
