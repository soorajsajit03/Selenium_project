package Testng_package;

import org.testng.annotations.Test;

public class priority_prgm {
	
	@Test
	public void abc() {
		
		System.out.println("TestMehtod 1");
	}
	
	@Test
	public void xyz() {
		
		System.out.println("TestMehtod 2");
	}
	
	@Test
	public void lmn() {
		
		System.out.println("TestMehtod 3");
	}
	

}



//// If prioritization is not  done then execution is done based on the alphabetical order of method
