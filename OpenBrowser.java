package com.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class OpenBrowser {
   public static void main(String[] args) throws InterruptedException {
	   WebDriver dr= new ChromeDriver();
	   //WebDriver dr1= new FirefoxDriver();
	   String s= "https://www.gmail.com"; 
	   dr.get(s);
	   dr.manage().window().maximize();
	    Thread.sleep(4000);
	    //String s1= dr.getTitle();
	   System.out.println(dr.getTitle());
	    dr.close();
}
}
