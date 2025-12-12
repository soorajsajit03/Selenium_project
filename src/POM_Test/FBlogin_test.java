package POM_Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import POM_Class.FBlogin_page;

public class FBlogin_test {
	
	
	
	WebDriver driver;
	
	
	@BeforeTest
	
	public void setup() {
		
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void testlogin() {
		
		FBlogin_page ob = new FBlogin_page(driver);
		ob.setvalues("sooraj@gmail.com", "sooraj2003");
		ob.login();
		
	}

}
