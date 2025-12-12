package Junit_Package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpathprogram {
	
	
	ChromeDriver driver;
	
	@Before
	public void setup() {
		
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();;
		
	}
	
	
	
	@Test
	public void xtest() {
		
		WebElement mail=driver.findElement(By.xpath("//input[@id='email']"));
		mail.sendKeys("soorajsajit@gmail.com");
		
		
		WebElement pass=driver.findElement(By.xpath("//input[@name='pass']"));
		pass.sendKeys("sooraj2003");
		
		WebElement login=driver.findElement(By.xpath("//button[@name='login']"));
		login.click();
		
	}
	
	

}
