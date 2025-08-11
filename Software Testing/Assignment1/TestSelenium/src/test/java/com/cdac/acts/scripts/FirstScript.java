package com.cdac.acts.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstScript {
	public static void main(String args[]) {
		WebDriver driver = new ChromeDriver();

		try {
			driver.get("https://www.saucedemo.com");
			Thread.sleep(1000);

			WebElement obj_username = driver.findElement(By.id("user-name"));
			WebElement obj_password = driver.findElement(By.id("password"));

			Thread.sleep(1000);

			obj_username.sendKeys("standard_user");
			obj_password.sendKeys("secret_sauce");

			Thread.sleep(1000);

			WebElement obj_loginButton = driver.findElement(By.id("login-button"));
			obj_loginButton.click();
			Thread.sleep(1000);

			Thread.sleep(2000);
			if (driver.getCurrentUrl().contains("inventory.html")) {
				System.out.println("Login successful!");
			} else {
				System.out.println("Login failed.");
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			driver.quit();
		}
	}
}
