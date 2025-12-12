package Testng_package;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class CopyPaste {
	
	
	ChromeDriver driver;
	
	@BeforeTest
	public void seup() {
		
		
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		
	}
	
	
	@Test
	
	public void copypaste() {
		
		
		WebElement name=driver.findElement(By.xpath("//input[@placeholder=\"Enter your full name\"]"));
		name.sendKeys("Sooraj");
		
		
		
		
		Actions act=new Actions(driver);
		act.keyDown(name,Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL);
		act.keyDown(name,Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);
		
		WebElement email=driver.findElement(By.xpath("//input[contains(@name,\"login\")]"));
		act.keyDown(email,Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);
		act.perform();
		
		
	}
	@AfterTest
	public void teardown() {
		driver.quit();
	}
	
	
	
	
	
	

}
