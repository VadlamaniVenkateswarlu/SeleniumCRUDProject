package com.packageSelenium;

import org.openqa.selenium.By;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class Website1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver obj=new ChromeDriver();
		obj.get("https://www.facebook.com/r.php?entry_point=login");
		
		
		
//		obj.findElement(By.id("email")).sendKeys("Typename");
//		obj.findElement(By.id("pass")).sendKeys("chari23");
//		obj.findElement(By.name("login")).click();
		
//		obj.findElement(By.linkText("Forgotten password?")).click();
//		obj.findElement(By.partialLinkText("Forgotten")).click();
//		obj.findElement(By.partialLinkText("password?")).click();

//      obj.findElement(By.xpath("//*[@id=\"u_0_0_LN\"]")).click();
   
//      obj.findElement(By.xpath("//input[@id='email']")).sendKeys("Chari");
//		obj.findElement(By.xpath("//input[@id='pass']")).sendKeys("Venkey@07");
		
		
		
		
//		obj.findElement(By.cssSelector("#email")).sendKeys("Chari@gmail.com");
//      obj.findElement(By.cssSelector("#pass")).sendKeys("Venkey@07");
//		obj.findElement(By.name("login")).click();
//

//		obj.findElement(By.xpath("//button[@name=\"login\"]")).click();	
		
		obj.findElement(By.xpath("//input[@name='firstname']")).sendKeys("Parvath");
		obj.findElement(By.xpath("//input[@name='lastname']")).sendKeys("Chari");
		
		
//		Select day=new Select(obj.findElement(By.id("day")));
////		day.selectByIndex(3);
////		day.selectByValue("27");
//		day.selectByVisibleText("20");
//		
		
	       Select day =new Select(obj.findElement(By.id("day")));
	       day.selectByIndex(6);

		
		Select month=new Select(obj.findElement(By.id("month")));
		month.selectByValue("5");
		
		
		
//		Select year = new Select(obj.findElement(By.id("year")));
//		year.selectByVisibleText("2002");

		
       Select year=new Select(obj.findElement(By.id("year")));
       year.selectByValue("2020");
       
       
       
       obj.findElement(By.xpath("//input[@value='1']")).click();
//       obj.findElement(By.xpath("//input[@value='2']")).click();
//       obj.findElement(By.xpath("//input[@value='-1']")).click();
//       
       
       int count = obj.findElements(By.xpath("//input[@type='radio']")).size();
       System.out.println("Total radio buttons: " + count);
     
       
       for(int i=0; i<count; i++) {
    	   obj.findElements(By.xpath("//input[@type='radio']")).get(i).click();

       
       }

		
		


		
		
	}

}
