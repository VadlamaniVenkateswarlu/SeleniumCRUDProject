package com.packageSelenium;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class PracticeLinks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.selenium.dev/");
		driver.manage().window().maximize();
		
//		int count=driver.findElements(By.tagName("a")).size();
//		System.out.println(count);
		
		
		WebElement web =driver.findElement(By.xpath("//*[@id=\"announcement-banner\"]/div/div/div"));
		System.out.println(web.findElements(By.tagName("a")).size());
		System.out.println(web.findElement(By.tagName("a")).getAccessibleName());
		

		
		List<WebElement> link=driver.findElements(By.tagName("a"));
		
	
	for(int i=0;i<link.size();i++) {
		if(!link.get(i).getText().isEmpty()) {
			String str=link.get(i).getText();
			link.get(i).click();
			System.out.println(str);
		   link=driver.findElements(By.tagName("a"));
		}
		
	}

	driver.quit();
	
	
	
		
	}

}
