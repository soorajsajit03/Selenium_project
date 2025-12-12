package Junit_Package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class amazon2 {
	
	
	
	ChromeDriver driver;
	
	@Before
	public void new1() {
		
		driver=new ChromeDriver();
		driver.get("https://www.amazon.com/");
		driver.manage().window().maximize();
		
		
	}
	
	
	
	@Test
	public void new2() {
		
		WebElement all=driver.findElement(By.xpath("//a[@id=\"nav-hamburger-menu\"]"));
		all.click();
		
		WebElement mob=driver.findElement(By.xpath("//a[@href=\"/gp/bestsellers/?ref_=nav_em_cs_bestsellers_0_1_1_2\"]"));
		mob.click();
		
		
		
	}
	
	

}
