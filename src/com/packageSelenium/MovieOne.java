package com.packageSelenium;

import org.openqa.selenium.By;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;



public class MovieOne {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
	WebElement	ser =driver.findElement(By.id("twotabsearchtextbox"));
	
	Actions act =new Actions(driver);
	act.moveToElement(ser).perform();
	ser.sendKeys("latest Computers");
	System.out.println(	ser.getText()
);
	ser.submit();
		
//		driver.get("https://www.google.com/");
//		driver.manage().window().maximize();
//		
//		
//
//	WebElement	ser=driver.findElement(By.className("gLFyf"));
//	Actions act =new Actions(driver);
//	act.moveToElement(ser).perform();
//	ser.sendKeys("Latest Computer");
//	ser.submit();
//		
//		
		

	}

}
