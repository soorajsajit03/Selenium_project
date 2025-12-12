package Testng_package;

import org.testng.annotations.Test;

public class Grouping_prgm {
	
	
	
	@Test(priority=1,groups="sanity")
	public void test1() {
		
		System.out.println("test1 method");
		
		
	}
	
	
	@Test(priority=2,groups="sanity")
	public void test2() {
		
		System.out.println("test2 method");
	}
	
	
	@Test(priority=3,groups="smoke")
	public void test3() {
		
		System.out.println("test3 method");
	}

}
