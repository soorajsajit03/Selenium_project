package Testng_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameter2prgm {
	
	
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setup() {
		
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
	}
	
	@Parameters({"Username","Password"})
	@Test
	public void logins(String Username,String Password) throws InterruptedException {
		
		WebElement user=driver.findElement(By.id("email"));
		user.sendKeys(Username);
		
		WebElement pass=driver.findElement(By.id("pass"));
		pass.sendKeys(Password);
		
		WebElement eye=driver.findElement(By.xpath("//div[contains(@id,\"u_0_4\")]"));
		eye.click();
		Thread.sleep(2000);
		
		WebElement log=driver.findElement(By.name("login"));
		log.click();
		
	}

}
