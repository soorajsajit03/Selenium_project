package Junit_Package;

import org.openqa.selenium.chrome.ChromeDriver;

public class Text_verification {
	
	
	
	
	static String url = "https://www.google.com/";
	
	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		driver.get(url);
		
		
		String src=driver.getPageSource();
		
		if(src.contains("google")) {
			
			System.out.println("Pass");
			
			
		}
		
		else {
			
			System.out.println("Fail");
			
			
		}
		
		driver.quit();
		
		
	}

}
