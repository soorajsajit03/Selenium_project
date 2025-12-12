package Junit_Package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_prgm2 {
	
	
	
	ChromeDriver driver;
	
	@Before
	public void setup() {
		
		driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		driver.manage().window().maximize();
		
		
	}
	
	
	@Test
	public void alertweb() throws InterruptedException {
		
		driver.findElement(By.xpath("//button[contains(text(),'click the button to display an  alert box')]")).click();
		Alert alrt=driver.switchTo().alert();
		String a=alrt.getText();
		System.out.println(a);
		Thread.sleep(2000);
		alrt.accept();
		
		driver.findElement(By.xpath("//a[contains(text(),'Alert with OK & Cancel ')]")).click();
		driver.findElement(By.xpath("//button[contains(text(),'click the button to display a confirm box ')]")).click();
		Alert canc=driver.switchTo().alert();
		Thread.sleep(2000);
		canc.dismiss();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(text(),'Alert with Textbox')]")).click();
		driver.findElement(By.xpath("//button[contains(text(),'click the button to demonstrate the prompt box')]")).click();
		Alert textt=driver.switchTo().alert();
		Thread.sleep(2000);
		textt.sendKeys("Sooraj");
		Thread.sleep(2000);
		textt.accept();
		
		
		
		
		
		
		
		
		
		
		
	}

}
