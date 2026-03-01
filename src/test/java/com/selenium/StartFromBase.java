package com.selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StartFromBase {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("");
		driver.manage().window().maximize();
		
		

	}

}
