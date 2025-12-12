package Junit_Package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon_search {
	
	
	
	ChromeDriver driver;
	
	
	@Before
	public void setup() {
		
		
		driver = new ChromeDriver();
		
		driver.get("https://www.amazon.com/");
		driver.manage().window().maximize();
		
		
	}
	
	
	
	
	@Test
	public void search() {
		
		WebElement sear=driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		
		sear.sendKeys("mobiles");
		
		WebElement but=driver.findElement(By.xpath("//input[@id='nav-search-submit-button']"));
		but.click();
		
		
	}

}
