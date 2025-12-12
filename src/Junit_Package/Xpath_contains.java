package Junit_Package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_contains {
	
	
	ChromeDriver driver;
	
	
	
	@Before
	public void setup() {
		
		driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		
	}
	
	
	@Test
	public void register() {
		
		
		
		
		
		WebElement email=driver.findElement(By.xpath("//input[contains(@id,'login')]"));
		email.sendKeys("sura@gmail.com");
		
		
		WebElement sign=driver.findElement(By.xpath("//a[contains(text(),'Sign In')]"));
		
		
		
		String text=sign.getText();
		System.out.println(text);
		
		
		
		String titl=sign.getDomAttribute("title");
		System.out.println(titl);
		
		String link=sign.getDomAttribute("href");
		System.out.println(link);
		
		
		
		
	}
	
	
	
	
}
