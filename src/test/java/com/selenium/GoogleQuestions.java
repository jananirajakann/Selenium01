package com.selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleQuestions {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		Thread.sleep(4000);
		WebElement txtSea = driver.findElement(By.id("APjFqb"));
		txtSea.sendKeys("games of thrones");
		driver.get("https://www.google.com/");
	
		 List<WebElement> txtSearch = driver.findElements(By.xpath("//ul[@role='listbox']//following::li"));
		 for (WebElement webElement : txtSearch) {
			 System.out.println(webElement);
		}
		
	}

}
