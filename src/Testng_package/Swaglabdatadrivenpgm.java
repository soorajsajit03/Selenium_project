package Testng_package;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import org.apache.poi.xssf.usermodel.XSSFCell;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Swaglabdatadrivenpgm {
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login() throws Exception
 
	{
		FileInputStream f=new FileInputStream("C:\\Users\\soora\\OneDrive\\Desktop\\Selenium Works\\Login.xlsx");
		XSSFWorkbook w=new XSSFWorkbook(f);
		XSSFSheet s=w.getSheet("login");
		int rowcount=s.getLastRowNum();
		for(int i=1;i<=rowcount;i++)
		{
			String Username=s.getRow(i).getCell(0).getStringCellValue();
			String Password=s.getRow(i).getCell(1).getStringCellValue();
			
			System.out.println("username:"+Username);
			System.out.println("password:"+Password);
			driver.navigate().refresh();
			
			WebElement us=driver.findElement(By.xpath("//*[@id=\"user-name\"]"));
			us.sendKeys(Username);
			
			WebElement pass=driver.findElement(By.xpath("//*[@id=\"password\"]"));
			pass.sendKeys(Password);
			Thread.sleep(2000);
			
			WebElement log=driver.findElement(By.xpath("//*[@id=\"login-button\"]"));
			log.click();
			
			String expecturl="https://www.saucedemo.com/inventory.html";
			String actualurl=driver.getCurrentUrl();
			
			if(expecturl.equals(actualurl))
			{
				System.out.println("Login success");
			}
			
			else
			{
				System.out.println("Login fail");
			}
		}
		
	}

}