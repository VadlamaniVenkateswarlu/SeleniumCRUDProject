package com.packageSelenium;



import org.openqa.selenium.By;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
 class Buttons {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://echoecho.com/htmlforms10.htm");
		driver.manage().window().maximize();
		
		
		
		driver.findElement(By.xpath("//input[@value='Cheese'])")).click();
		
		
//		driver.findElement(By.xpath("//input[@value='Milk']"));
////
//		System.out.println(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
//		
////		
//		driver.findElement(By.xpath("//input[@value='Cheese']"));
//
//		System.out.println(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());

//		driver.findElement(By.xpath("//input[@value='Milk']")).click();
//		driver.findElement(By.xpath("//input[@value='Chesse']")).click();
		
		
		
//		 int count =driver.findElements(By.xpath("//input[@name='group1']")).size();
//		 System.out.println("The total number of Elements:"+ count);
//		 
//		 for(int j=0;j<count;j++) {
//			 driver.findElements(By.xpath("//input[@name='group1']")).get(j).click();
//			 System.out.println(driver.findElements(By.xpath("//input[@name='group1']")).get(j).getAttribute("value"));
// 			 
//		 } 
//		 
//		 
//		 System.out.println();
//		 
//		 
		 
//	 int count1=driver.findElements(By.xpath("//input[@name='group2']")).size();
//		 System.out.println(count1);
//		 for (int i=0;i<count1;i++) {
//			 driver.findElements(By.xpath("//input[@name='group2']")).get(i).click();
//           System.out.println(driver.findElements(By.xpath("//input[@name='group2']")).get(i).getAttribute("value"));
//		 }
//		 
//		 
//		 
//		 
//		 int count2=driver.findElements(By.xpath("//input[@type='radio']")).size();
//		 System.out.println(count2);
//		 for (int i=0;i<count2;i++) {
//			 driver.findElements(By.xpath("//input[@type='radio']")).get(i).click();
//           System.out.println(driver.findElements(By.xpath("//input[@type='radio']")).get(i).getAttribute("value"));
//		 }
////		 
//		List<WebElement> group1 = driver.findElements(By.xpath("//input[@name='group1']"));
//
//		// Loop through all radio buttons in group1
//		for (int i = 0; i < group1.size(); i++) {
//
//		    // Get the value attribute (example: Milk, Butter, Cheese)
//		    String text = group1.get(i).getAttribute("value");
//
//		    // Check if the value is "Milk"
//		    if (text.equals("Milk")) {
//		        group1.get(i).click();
//		        System.out.println("Clicked on: " + text);
//		        break; // stop after clicking Milk
//		    }
		}

		 
	}


