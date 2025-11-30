package com.packageSelenium;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Alrtmsg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	WebDriver driver= new 	ChromeDriver();
//	driver.get("https://www.w3schools.com/js/tryit.asp?filename=tryjs_alert");
//	driver.switchTo().frame("iframeResult");
//	driver.findElement(By.xpath("/html/body/button")).click();
//		driver.switchTo().alert().accept();
//		
//		
		
		
//driver.get("https://www.w3schools.com/js/tryit.asp?filename=tryjs_confirm");
//		
//		driver.switchTo().frame("iframeResult");
//		
//		driver.findElement(By.xpath("/html/body/button")).click();
//		driver.switchTo().alert().dismiss();
	
	
	driver.get("https://www.w3schools.com/js/tryit.asp?filename=tryjs_prompt");
	driver.manage().window().maximize();
	driver.switchTo().frame("iframeResult");
	
	driver.findElement(By.xpath("/html/body/button")).click();
	driver.switchTo().alert().sendKeys("Chari is the best ");
	driver.switchTo().alert().accept();
	driver.switchTo().alert().dismiss();
		
	}

}
