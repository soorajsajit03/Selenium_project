package Junit_Package;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Response_CodeFB {
	
	ChromeDriver driver;
	
	
	@Before
	public void setup() {
		
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		
	}
	
	
	
	@Test
	
	public void respose() {
		
		List<WebElement> li =driver.findElements(By.tagName("a"));
		System.out.println("Totoal no f size is "+li.size());
		
		for(WebElement ele:li) {
			
			
			String link=ele.getDomAttribute("href");
			verify(link);
			
			
		}
		
		
		
	}



	private void verify(String link) {
		try
		{
			URI ob=new URI(link);
			HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
			if(con.getResponseCode()==200) {
				
				
				System.out.println("'The link is successfull "+link);
				
			}
			
			else if(con.getResponseCode()==404) {
				
				System.out.println("Broken link is "+link);
			}
			
			else {
				
				System.out.println("Invalid link "+link);
				
			}
			
			
			
			
			
		}
		
		
		catch(Exception e) {
			
			System.out.println(e.getMessage());
			
		}
		
		// TODO Auto-generated method stub
		
	}
	
	
	
		
		
	
	

}
