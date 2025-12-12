package Testng_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datadriven_testprgm {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
	}
	
	
	
	@Test
	
	public void logindemo() {
		
		String expected_url="https://practicetestautomation.com/logged-in-susfully/";
		String curr_url;
		
		
		WebElement user=driver.findElement(By.xpath("//*[@id=\"username\"]"));
		user.sendKeys("student");
		WebElement pass=driver.findElement(By.xpath("//*[@id=\"password\"]"));
		pass.sendKeys("Password123");
		WebElement sub=driver.findElement(By.xpath("//*[@id=\"submit\"]"));
		sub.click();
		curr_url=driver.getCurrentUrl();
//		if(curr_url.equals(expected_url)) {
//			
//			System.out.println("Logged in succesfully");
//			
//		}
//		
//		else {
//			
//			System.out.println("Unsuccesfull");
//			
//		}
		
		Assert.assertEquals(expected_url,curr_url);
		System.out.println("Login pass");
		
		
		
		
	}
	
	

}
