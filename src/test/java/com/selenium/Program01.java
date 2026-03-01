package com.selenium;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program01 {
public static void main(String[] args) {
	
	
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.amazon.in/");
	driver.manage().window().maximize();
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	WebElement searchBox = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
	searchBox.sendKeys("iphone",Keys.ENTER);
	List<WebElement> price = driver.findElements(By.xpath("//span[@class='a-price-whole']"));
	for (WebElement p : price) {
		String text = p.getText();
		System.out.println(text);
	}
	String[] toFindMax= {"51,990","66,900","1,34,900","51,499","1,16,900","42,150","1,89,900","1,09,999","74,999"};
	Arrays.sort(toFindMax);
	System.out.println(Arrays.toString(toFindMax));
	
}
}
