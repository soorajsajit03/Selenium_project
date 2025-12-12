package Testng_package;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AutoITprgm {
	
	WebDriver driver;
	
	@BeforeTest
	
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.ilovepdf.com/word_to_pdf");
	}
	
	@SuppressWarnings("deprecaion")
	@Test
	public void main() throws InterruptedException, IOException {
		
		
		driver.findElement(By.xpath("//*[@id=\"pickfiles\"]/span")).click();
		Thread.sleep(3000);
		Runtime.getRuntime().exec("\"C:\\Users\\soora\\Downloads\\Fileupload.exe\"");
		Thread.sleep(3000);
		
	}

}
