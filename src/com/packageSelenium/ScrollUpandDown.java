package com.packageSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.interactions.Actions;



public class ScrollUpandDown {
 
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

	    WebDriver obj=new ChromeDriver();
		obj.get("https://www.selenium.dev/");
		
        obj.manage().window().maximize();
		
//        Actions act=new Actions(obj);
//		act.sendKeys(Keys.PAGE_DOWN).build().perform();
//		act.sendKeys(Keys.PAGE_DOWN).build().perform();
//		act.sendKeys(Keys.PAGE_DOWN).build().perform();
//		act.sendKeys(Keys.PAGE_DOWN).build().perform();
//		act.sendKeys(Keys.PAGE_DOWN).build().perform();
//		act.sendKeys(Keys.PAGE_DOWN).build().perform();
//
//		
//		for(int i=0; i<6;i++) {
//			act.sendKeys(Keys.PAGE_DOWN).build().perform();
//			}
//		
//		act.sendKeys(Keys.PAGE_UP).build().perform();
//		act.sendKeys(Keys.PAGE_UP).build().perform();
//		act.sendKeys(Keys.PAGE_UP).build().perform();
//		act.sendKeys(Keys.PAGE_UP).build().perform();
//		act.sendKeys(Keys.PAGE_UP).build().perform();
//
//		for(int j=0;j<6;j++) {
//			act.sendKeys(Keys.PAGE_UP).build().perform();
//			
//		}
//		
		
//     ((JavascriptExecutor) obj).executeScript("scroll (0,5000)");
        
//        JavascriptExecutor je = (JavascriptExecutor) obj;
//        WebElement we = obj.findElement(By.xpath("/html/body/div/main/div[12]/div/div/h2"));
//        je.executeScript("arguments[0].scrollIntoView(true);", we);

        
        JavascriptExecutor  je= (JavascriptExecutor)obj;
        
        WebElement we=obj.findElement(By.xpath("/html/body/div/main/div[12]/div/div/h2"));
        Thread.sleep(500) ;
        je.executeScript("arguments[5].scrollingview(true);" ,we); 
        Thread.sleep(500) ;
obj.quit();
     
		
		
	}

}
