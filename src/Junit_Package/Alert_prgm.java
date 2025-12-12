package Junit_Package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_prgm {
	
	
	ChromeDriver driver;
	
	@Before
	public void setup() {
		
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/soora/Downloads/Alert.html");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void test() throws InterruptedException {
		
		
		driver.findElement(By.xpath("//input[@value=\"Display alert box\"]")).click();
		
		
		
		Alert alrt=driver.switchTo().alert();
		String a=alrt.getText();
		System.out.println(a);
		Thread.sleep(2000);
		alrt.accept();
		
		
		WebElement first=driver.findElement(By.xpath("//input[@name=\"firstname\"]"));
		first.sendKeys("Sooraj");
		WebElement last=driver.findElement(By.xpath("//input[@name=\"lastname\"]"));
		last.sendKeys("Sajit");
		WebElement sub=driver.findElement(By.xpath("//input[@value=\"Submit\"]"));
		sub.click();
		
		
		
	}
	
	
	

}
