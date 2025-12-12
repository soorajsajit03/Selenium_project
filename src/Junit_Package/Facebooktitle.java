package Junit_Package;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebooktitle {
	
	ChromeDriver driver;
	@Before
	public void setup() {
		
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();     // To make browser window maximized
		
		
	}
	
	
	@Test
	public void title() {
		
		 String exp_title="Facebook – log in or sign up";
		 
		 String act_title=driver.getTitle();
		 
		 System.out.println(act_title);
		 
		 if(exp_title.equals(act_title)) {
			 
			 System.out.println("Title is matching");
		 }
		 
		 else {
			 
			 System.out.println("Title not matching");
			 
		 }
		
	}
	
	@After
	public void teardown() {
		
		driver.quit();            //To close the browser window after opening in Before annotation
		//driver.close();
		
		
	}
	

}
