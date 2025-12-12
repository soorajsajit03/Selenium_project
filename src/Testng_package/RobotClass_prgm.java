package Testng_package;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class RobotClass_prgm {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setup() {
		
		driver=new ChromeDriver();
		driver.get("https://www.ilovepdf.com/word_to_pdf");
		driver.manage().window().maximize();
		
		
	}
	
	@Test
	public void robotprgm() throws AWTException {
		
		WebElement uploadbutton=driver.findElement(By.xpath("//*[@id=\"pickfiles\"]/span"));
		uploadbutton.click();
		
		fileupload("C:\\Users\\soora\\Downloads\\Untitled document.docx");
		
		
		
	}

	private void fileupload(String p) throws AWTException {
		// TODO Auto-generated method stub
		
		StringSelection strselection=new StringSelection(p);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(strselection,null);
		
		
		Robot rob=new Robot();
		rob.delay(3000);
		rob.keyPress(KeyEvent.VK_CONTROL);
		rob.keyPress(KeyEvent.VK_V);
		rob.keyRelease(KeyEvent.VK_V);
		
		
		rob.keyRelease(KeyEvent.VK_CONTROL);
		rob.keyPress(KeyEvent.VK_ENTER);
		rob.keyRelease(KeyEvent.VK_ENTER);
		
		
	}
	
	

}
