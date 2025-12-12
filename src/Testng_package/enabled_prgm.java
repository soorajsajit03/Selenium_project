package Testng_package;

import org.testng.annotations.Test;

public class enabled_prgm {
	
	
	@Test(priority=2)
	public void abc() {
		
		System.out.println("abcTestMehtod 1");
	}
	
	@Test(priority=1)
	public void xyz() {
		
		System.out.println("xyzTestMehtod 2");
	}
	
	@Test(priority=3,enabled=false)
	public void lmn() {
		
		System.out.println("lmnTestMehtod 3");
	}
	
	
	@Test(priority=4,invocationCount=3)
	public void efg() {
		
		System.out.println("efgTestmethd 4");
	}

}
