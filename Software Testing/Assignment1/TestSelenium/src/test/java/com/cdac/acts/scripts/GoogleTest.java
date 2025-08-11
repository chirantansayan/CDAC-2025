package com.cdac.acts.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class GoogleTest {
	public static void main(String args[]) {
		
		WebDriver driver = new ChromeDriver();
		
		try {
			driver.get("https://www.google.com");
			Thread.sleep(1000);
			
			WebElement obj_search = driver.findElement(By.className("gLFyf"));
			obj_search.sendKeys("Virat Kohli");
			Thread.sleep(1000);
			
			WebElement obj_click = driver.findElement(By.className("gNO89b"));
			obj_click.click();
			Thread.sleep(30000);
			
			if (driver.getCurrentUrl().contains("")) {
				System.out.println("Search successful!");
			} else {
				System.out.println("Search failed.");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			driver.quit();
		}
	}
}