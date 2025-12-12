package Testng_package;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Window_handlerprgm {
	
	
	WebDriver driver;
	
	
	@BeforeTest
	
	public void setup() {
		
		driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void windowhandle() throws InterruptedException {
		
		String parentwindow= driver.getWindowHandle();
		System.out.println("title of the google "+ driver.getTitle());
		
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.facebook.com/");
		System.out.println(driver.getTitle());
		
		
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.ebay.com/");
		System.out.println(driver.getTitle());
		
		
		
		ArrayList<String> windowsdetails=new ArrayList<>(driver.getWindowHandles());
		
		driver.switchTo().window(windowsdetails.get(1));
		System.out.println(driver.getTitle());
		Thread.sleep(2000);
		driver.switchTo().window(parentwindow);
	
	}
	
	
	@AfterTest
	public void ends() {
		
		driver.close();
		
		
	}

}
