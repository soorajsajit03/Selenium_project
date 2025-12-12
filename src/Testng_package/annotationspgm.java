package Testng_package;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class annotationspgm {
	
	@BeforeTest
	
	public void beforetestmethod() {
		
		System.out.println("Beforetest method");
	}
	
	
	@BeforeMethod
	
	public void beforemethod() {
		
		
		System.out.println("Beforemethod method");
	}
	
	
	@Test
	public void testmethod() {
		
		
		System.out.println("@Testmethod");
	}
	
	
	@Test
	public void testmethod1() {
		
		
		System.out.println("@Testmethod");
	}
	
	
	
	@Test
	public void testmethod2() {
		
		
		System.out.println("@Testmethod");
	}
	
	
	@AfterMethod
	public void aftermethod() {
		
		System.out.println("Aftermethod method");
		
		
	}
	
	@AfterTest
	public void aftertest() {
		
		System.out.println("Aftertest method");
	}
	

}
