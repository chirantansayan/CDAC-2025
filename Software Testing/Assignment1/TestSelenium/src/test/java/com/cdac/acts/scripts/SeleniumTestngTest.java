package com.cdac.acts.scripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SeleniumTestngTest {
	WebDriver driver;

	@Test
	public void validateGoogle() {
		driver = new ChromeDriver();
		// driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		Assert.assertTrue(driver.getTitle().equals("Google"));
	}

	WebDriver driver1;
	
	@Test
	public void validateLinkedin() {
		driver1 = new ChromeDriver();
		driver1.get("https://in.linkedin.com/");
		Assert.assertTrue(driver1.getTitle().equals("Linkedin"));
	}

	WebDriver driver2;

	@Test
	public void validateYoutube() {
		driver2 = new ChromeDriver();
		driver2.get("https://www.youtube.com/");
		Assert.assertTrue(driver2.getTitle().equals("Youtube"));
	}
}
