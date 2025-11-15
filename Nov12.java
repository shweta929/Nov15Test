package com.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Nov12 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
   WebDriver dd= new ChromeDriver();
   dd.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
   Thread.sleep(4000);
  // dd.findElement(By.xpath("//input[@id='gender']//following::input[1]")).click();
	WebElement state= dd.findElement(By.xpath("//select[@id='state']"));
	 Select sr= new Select(state);
	 sr.selectByIndex(2);
	 dd.findElement(By.name("picture")).sendKeys("C:\\Users\\CDAC\\Pictures\\Screenshots\\Screenshot 2024-04-21 111620.png");
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	}

}
