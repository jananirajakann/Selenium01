package com.selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Tables {
	public static void main(String[] args) {
		
	
WebDriver driver=new ChromeDriver();
driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
List<WebElement> tabRow = driver.findElements(By.tagName("tr"));

for(int i=0;i<tabRow.size();i++) {
	
	WebElement row = tabRow.get(i);
	
	List<WebElement> tabhed = driver.findElements(By.tagName("td"));
	
		for(int j=0;j<tabhed.size();j++) {
			
			WebElement head = tabhed.get(j);
			String text = head.getText();
			if(text.equals("Alden")) {
			System.out.println(text);
			System.out.println(i+1);
			System.out.println(j+1);

			
			
		}}
	
}
}
}