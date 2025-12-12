package Junit_Package;

import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class linkcount {
	
	
	
	
	ChromeDriver driver;
	
	@Before
	public void setup() {
		
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	
	@Test
	public void counts() {
		
		WebElement forget=driver.findElement(By.xpath("//a[contains(text(),'Forgotten password?')]"));
		
		
		String fo=forget.getText();
		System.out.println(fo);
		
		String link=forget.getDomAttribute("href");
		System.out.println(link);
		
		
		
		
		
		List<WebElement> li=driver.findElements(By.tagName("a"));
		int linkcnt=li.size();
		System.out.println("No of links is "+linkcnt);
		
		
		if(linkcnt==30) {
			
			System.out.println("True");
		}
		
		else {
			System.out.println("False");
		}
		
		
		
		for(WebElement e:li) {
			
			String lin=e.getDomAttribute("href");
			String linktext=e.getText();
			System.out.println(lin +"----" + linktext);
			
			
			
		}
		
		
		
	}
	
	@After
	public void teardown() {
		
		driver.quit();
		
		
	}

}
