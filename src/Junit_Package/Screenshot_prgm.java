package Junit_Package;

import java.io.File;
import java.io.IOException;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot_prgm {
	
	ChromeDriver driver;
	
	@Before
	public void setup() {
	driver=new ChromeDriver();
	driver.get("https://www.facebook.com/");
	driver.manage().window().maximize();
	
	}
	
	
	@Test
	public void screen() throws IOException {
		
		File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s,new File("C:\\Users\\soora\\OneDrive\\Desktop\\Selenium Works\\Screenshot\\Facebook.png"));
	}
	
	
	
	

}
