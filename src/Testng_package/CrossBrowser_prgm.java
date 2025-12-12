package Testng_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowser_prgm {
	
	WebDriver driver;
	@Parameters("browser")
	@BeforeTest
	public void setup(String browser) {
		
		if(browser.equalsIgnoreCase("chrome")) {
			
			driver=new ChromeDriver();
			System.out.println("Chrome browser loaded");
		}
		
		else if(browser.equalsIgnoreCase("firfox")) {
			
			driver=new FirefoxDriver();
			System.out.println("firefox browser is added");
		}
		
		else {
			
			driver=new InternetExplorerDriver();
			System.out.println("Intenet explorer is added");
		}
		
		
		
		
	}
	
	@Test
	public void open() {
		
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
	}
	

}
