package POM_Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import POM_Class.KP_page;

public class KP_Testpage {
	
	
	WebDriver driver;
	
	
	@BeforeTest
	
	public void setup() {
		
		
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
		
	}
	
	
	@Test
	
	public void kptest() {
		
		KP_page ob = new KP_page(driver);
		ob.login("soorajsajit@gmail.com","sooraj2003");
		ob.sign();
		
	}
	
	
	
	
	
	

}
