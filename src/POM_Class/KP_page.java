package POM_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class KP_page {
	
	
	WebDriver driver;
	
	
	
	By kpusername=By.id("ulogin");
	By kppassword=By.id("upass");
	By loginbut=By.id("sub_logbtn");
	
	
	
	public KP_page(WebDriver driver) {
		
		this.driver=driver;
		
		
		
	}
	
	
	public void login(String user,String pass) {
		
		driver.findElement(kpusername).sendKeys(user);
		driver.findElement(kppassword).sendKeys(pass);
		
		
		
	}
	
	
	public void sign() {
		
		driver.findElement(loginbut).click();
		
	}
	

}
