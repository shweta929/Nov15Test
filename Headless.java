package com.test;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import com.google.common.io.Files;

public class Headless {

	public static void main(String[] args) throws Exception {
   WebDriver dr= new ChromeDriver();
   dr.get("https://accounts.saucelabs.com/am/XUI/#login/");
   
   //a.doubleClick(txtbox).build().perform();
	/*
	 * File sc=((TakesScreenshot)dr).getScreenshotAs(OutputType.FILE);
	 * Files.copy(sc,new File("C:\\Users\\CDAC\\Desktop\\Pract\\img2.png"));
	 */
   File screnshot=((TakesScreenshot)dr).getScreenshotAs(OutputType.FILE);
   Files.copy(screnshot,new File("C:\\Users\\CDAC\\Desktop\\PD\scr.png"));
	//File sc1=((TakesScreenshot)dr).getScreenshotAs(OutputType.FILE);
	//Files.copy(sc1,new File("C:\\Users\\CDAC\\Desktop\\Pract\\img4.png"));
	}

}
