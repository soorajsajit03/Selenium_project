package Junit_Package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Google_search {
	
	
	
	ChromeDriver driver;
	
	
	@Before
	public void setup() {
		
		driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
	}
	
	
	@Test
	public void mob() {
		
		WebElement sear=driver.findElement(By.xpath("//textarea[@id='APjFqb']"));
		sear.sendKeys("Mobiles",Keys.ENTER);
		
		
		
		
		
		
	}
	

}
