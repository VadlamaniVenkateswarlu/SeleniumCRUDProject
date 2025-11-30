package com.packageSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

public class Conform {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		WebDriver driver=new InternetExplorerDriver();
		
		driver.get("https://www.w3schools.com/js/tryit.asp?filename=tryjs_confirm");
		
		driver.switchTo().frame("iframeResult");
		
		driver.findElement(By.xpath("/html/body/button")).click();
		driver.switchTo().alert().accept();
		
	}

}
