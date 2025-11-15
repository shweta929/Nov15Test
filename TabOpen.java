package com.test;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabOpen {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver d= new ChromeDriver();
d.manage().window().maximize();
String pw=d.getWindowHandle();
d.get("https://demo.automationtesting.in/Alerts.html");
d.findElement(By.xpath("//button[@onclick='alertbox()']")).click();
Alert al=d.switchTo().alert();
al.accept();

		}

}
