package Junit_Package;


import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators_prgm {
	
	
	ChromeDriver driver;
	@Before
	public void setup() {
		
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		
		
	}
	
	@Test
	public void login() {
		
		//driver.findElement(By.id("email")).sendKeys("soorajsajit@gmail.com");
		
		WebElement email=driver.findElement(By.id("email"));
		email.sendKeys("soorajsajit@gmail.com");
		
		WebElement pass=driver.findElement(By.id("pass"));
		pass.sendKeys("sooraj2003");
		
		
		WebElement loginbutton=driver.findElement(By.name("login"));
		loginbutton.click();
		
		
	}
	
	//@After
	//public void finish() {
		
		//driver.quit();
		
	//}
	
	
	
	
}