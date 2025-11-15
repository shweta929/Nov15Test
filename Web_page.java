package com.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Web_page {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
  WebDriver d= new ChromeDriver();
  d.get("https://practicetestautomation.com/practice-test-login/");
  d.manage().window().fullscreen();
  WebElement we=d.findElement(By.id("submit"));
  we.click();
  WebElement message=d.findElement(By.id("error"));
  
   Thread.sleep(4000);
   System.out.println(message.getText());
   
}
}