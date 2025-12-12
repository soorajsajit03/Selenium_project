package Junit_Package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Homework_Prgm {
	
	
	
	ChromeDriver driver;
	
	
	@Before 
	public void setup() {
		
		driver= new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
	}
	
	
	
	@Test
	public void check() {
		
		WebElement user = driver.findElement(By.id("ulogin"));
		user.sendKeys("abc@gmail.com");
		
		WebElement pass=driver.findElement(By.id("upass"));
		pass.sendKeys("1234");
		
		
		WebElement but=driver.findElement(By.id("sub_logbtn"));
		but.click();
		
		
		
	}
	
	
	
	

}
