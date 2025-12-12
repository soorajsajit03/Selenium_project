package POM_Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import POM_Class.FBlogin_fact;
import POM_Class.FBlogin_page;

public class FB_logintestfact {
	
	
	
WebDriver driver;
	
	
	@BeforeTest
	
	public void setup() {
		
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void testlogin() {
		
		FBlogin_fact ob = new FBlogin_fact(driver);
		ob.setvalues("sooj@gmail.com", "sooraj2003");
		ob.login();

}
}
