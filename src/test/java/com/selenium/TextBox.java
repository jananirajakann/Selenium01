package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TextBox {
public static void main(String[] args) {
	System.setProperty("webdriver.chrome.driver", "J:\\Selenium\\chromedriver-win64\\chromedriver.exe");
	WebDriver driver=new ChromeDriver();
	driver.get("https://letcode.in/test");
	
	WebElement edit=driver.findElement(By.linkText("Edit"));
	edit.click();
	
	
	WebElement name=driver.findElement(By.id("fullName"));
	name.sendKeys("Janani");
	
	WebElement keyBoardText=driver.findElement(By.id("join"));
	keyBoardText.sendKeys("janani");
	
	/*
	 * WebElement findMe=driver.findElement(By.id("getMe"));
	 * findMe.getAttribute(null);
	 */
	
	WebElement t1=driver.findElement(By.xpath("/html/body/app-root/app-input/section[1]/div/div/div[1]/div/div/div[4]/label"));
	t1.clear();
	
	
	
	
	
}
}
