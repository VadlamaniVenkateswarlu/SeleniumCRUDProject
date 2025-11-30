package com.packageSelenium;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Howmanylinks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.selenium.dev/");
		driver.manage().window().maximize();
		
//	int count =driver.findElements(By.tagName("a")).size();
//	System.out.println(count);
	
//	
//	WebElement Link=driver.findElement(By.xpath("/html/body/div/main/div[12]/div/div"));
//	System.out.println(Link.findElements(By.tagName("a")).size());
//	System.out.println(Link.findElement(By.tagName("a")).getAccessibleName());



	
	
	
	WebElement Link=driver.findElement(By.xpath("/html/body/div/footer/div/div/div"));
	System.out.println(Link.findElements(By.tagName("a")).size());
	System.out.println(Link.findElement(By.tagName("a")).getAccessibleName());


	driver.quit();
	
	
	}

}
