package Testng_package;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datadriven2 {
ChromeDriver driver;
	
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
	}
	
	
	
	@Test
	public void logindemo() throws IOException, InterruptedException {
		
		FileInputStream f=new FileInputStream("C:\\Users\\soora\\OneDrive\\Desktop\\Selenium Works\\Login.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(f);
		XSSFSheet sh=wb.getSheet("login");
		int rowcount=sh.getLastRowNum();
		System.out.println(rowcount);
		
		for(int i=1;i<=rowcount;i++) {
			
			String username=sh.getRow(i).getCell(0).getStringCellValue();
			String password=sh.getRow(i).getCell(1).getStringCellValue();
			
			System.out.println("username "+ username);
			System.out.println("password "+ password);
			driver.navigate().refresh();
			
			driver.findElement(By.xpath("//*[@id=\"username\"]")).sendKeys(username);
			driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(password);
			Thread.sleep(2000);
			driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
			String expected_url="https://practicetestautomation.com/logged-in-successfully/";
			String curr_url=driver.getCurrentUrl();
//			if(expected_url.equals(curr_url)) {
//				System.out.println("Login success");
//				
//				
//			}
//			
//			else {
//				
//				System.out.println("Login failed");
//				
//			}
			
			XSSFCell cell = sh.getRow(i).createCell(2);
			if (expected_url.equals(curr_url))
			{
			    System.out.println("Login Successfull");
			    cell.setCellValue("pass");
			}
			else
			{
			    System.out.println("Login Failed");
			    cell.setCellValue("fail");
			}

			FileOutputStream outputStream = new FileOutputStream("C:\\Users\\soora\\OneDrive\\Desktop\\Selenium Works\\Login.xlsx");
			wb.write(outputStream);
			}
		
			
	}
			
		
		
		
		
		
		
		
		
		
		

}

