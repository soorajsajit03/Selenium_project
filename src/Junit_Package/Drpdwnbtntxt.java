package Junit_Package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Drpdwnbtntxt {
	
	ChromeDriver driver;
	
	
	@Before
	
	public void setup() {
		
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		
		
		
		
	}
	
	
	@Test
	
	
	public void dropdown() throws InterruptedException {
		
		WebElement day=driver.findElement(By.xpath("//select[contains(@name,'DOB_Day')]"));
		Select ob=new Select(day);
		ob.selectByValue("02");
		Thread.sleep(2000);
		
		WebElement month=driver.findElement(By.xpath("//select[contains(@name,'DOB_Month')]"));
		Select mon=new Select(month);
		mon.selectByVisibleText("FEB");
		Thread.sleep(2000);
		
		WebElement year=driver.findElement(By.xpath("//select[contains(@name,'DOB_Year')]"));
		Select yer=new Select(year);
		yer.selectByIndex(5);
		Thread.sleep(2000);
		
		
		
		
	}
	
	
	
		
	
		
	
	
	
	
	

}
