package POM_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FBlogin_page {
	
	
	
	WebDriver driver;
	
	
	By fbemail=By.id("email");
	By fbpasswrd=By.id("pass");
	By fblogin=By.name("login");
	
	
	
	public FBlogin_page(WebDriver driver) {
		this.driver=driver;
		
		
	}
	
	
	public void setvalues(String email,String password) {
		
		
		driver.findElement(fbemail).sendKeys(email);
		driver.findElement(fbpasswrd).sendKeys(password);
		
		
	}
	
	public void login() {
		
		driver.findElement(fblogin).click();
		
	}
	
	
	

}
