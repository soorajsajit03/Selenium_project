package Testng_package;

import org.testng.annotations.Test;

public class priorityprgm2 {
	
	
	
	@Test(priority=2)
	public void abc() {
		
		System.out.println("TestMehtod 1");
	}
	
	@Test(priority=1)
	public void xyz() {
		
		System.out.println("TestMehtod 2");
	}
	
	@Test(priority=3)
	public void lmn() {
		
		System.out.println("TestMehtod 3");
	}

}
