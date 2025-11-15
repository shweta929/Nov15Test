package com.test;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class De {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
   WebDriver fd= new ChromeDriver();
   fd.get("https://www.google.com");
   Thread.sleep(2000);
 
   //Thread.sleep(2000);
   fd.get("https://www.gmail.com");
   fd.navigate().back();
   System.out.println(fd.manage().window().getSize());
	Dimension d= new Dimension(500, 850);
	fd.manage().window().setSize(d);
	
	}

}
