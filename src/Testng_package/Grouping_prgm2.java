package Testng_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Grouping_prgm2 {
	
	ChromeDriver driver;
	@BeforeTest(alwaysRun=true)
	
	public void setup() {
		
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		System.out.println("setup method");
		
	}
	
	
	@Test(priority=1,groups="verify")
	public void urlvalidation() {
		
		String url=driver.getCurrentUrl();
		System.out.println(url);
		System.out.println("urlvalidationmethod");
		
		
		
		
	}
	
	@Test(priority=2,groups="validaion")
	public void titlevalidation() {
		
		String title=driver.getTitle();
		System.out.println(title);
		System.out.println("title validation method");
		
	}
	
	@Test(priority=3,groups={"logingrp","verify"})
	
	public void login() {
		
		WebElement username=driver.findElement(By.id("email"));
		username.sendKeys("Sooraj");
		
		WebElement password=driver.findElement(By.id("pass"));
		password.sendKeys("sabu123");
		
		WebElement loginbutton=driver.findElement(By.name("login"));
		loginbutton.click();
		
		
	}
	
	@AfterTest
	public void teardown() {
		
		driver.quit();
		
		
	}
	

}
