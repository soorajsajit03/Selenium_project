package Junit_Package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertprgm {
	
	ChromeDriver driver;
	 @Before
	 public void setup() {
		 driver= new ChromeDriver();
		 driver.get("\"C:\\Users\\USER\\OneDrive\\Desktop\\alert.html\"");
		 
	 }
	 @Test
	 public void alertmthd()
	 {
		 driver.findElement(By.xpath("/html/body/input[1]")).click();
		 Alert alrt = driver.switchTo().alert(); //Switch to alert box
		 String text = alrt.getText();
		 System.out.println("alert text =" + text);
		 alrt.accept(); //ok
		 
		 driver.findElement(By.xpath("/html/body/input[2]")).sendKeys("abc");
		 driver.findElement(By.xpath("/html/body/input[3]")).sendKeys("abc");
		 driver.findElement(By.xpath("/html/body/input[2]")).click();

	}
	}
	


