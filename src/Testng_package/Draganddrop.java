package Testng_package;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Draganddrop {
	
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setup() {
		
		driver=new ChromeDriver();
		driver.get("https://webdriveruniversity.com/Actions/index.html");
		driver.manage().window().maximize();
		
	}
	
	
	@Test
	public void dragdrop() throws InterruptedException {
		
		WebElement src=driver.findElement(By.xpath("//*[@id=\"draggable\"]/p/b"));
		WebElement des=driver.findElement(By.xpath("//*[@id=\"droppable\"]/p/b"));
		Actions act=new Actions(driver);
		act.dragAndDrop(src, des);
		act.perform();
		WebElement doub=driver.findElement(By.xpath("//*[@id=\"double-click\"]/h2"));
		act.doubleClick(doub);
		act.perform();
		
		WebElement hover1=driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[1]/button"));
		act.moveToElement(hover1);
		act.perform();
		driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[1]/div/a")).click();
		Alert alrt= driver.switchTo().alert();
		Thread.sleep(2000);
		alrt.accept();
		
		WebElement hover2=driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[2]/button"));
		act.moveToElement(hover2);
		act.perform();
		
		
	
		
		
		driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[2]/div/a")).click();
		Alert alrt1= driver.switchTo().alert();
		Thread.sleep(2000);
		alrt1.accept();
		
		WebElement hover3=driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[3]/button"));
		act.moveToElement(hover3).perform();
		driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[3]/div/a[1]")).click();
		Alert alert2= driver.switchTo().alert();
		Thread.sleep(2000);
		alert2.accept();
		WebElement hover4=driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[3]/button"));
		act.moveToElement(hover3).perform();
		driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[3]/div/a[2]")).click();
		Alert alert3=driver.switchTo().alert();
		Thread.sleep(2000);
		alert3.accept();
	
		
		
		WebElement clickhold=driver.findElement(By.xpath("//*[@id=\"click-box\"]/p"));
		act.clickAndHold(clickhold).perform(); 
		
		Thread.sleep(10000);
		act.release().perform();
		
		
		
	}
	
	

}
