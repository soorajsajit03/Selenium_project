package Testng_package;

import org.testng.annotations.Test;

public class dependson_methods {
	
//	    @Test(enabled=false)
//	    public void reg() {
//		
//		System.out.println("reg method");
//		
//		
//	}	
	    
	    
	    @Test
	    public void reg() {
		
		System.out.println("reg method");
		
		
	}
		@Test(dependsOnMethods="reg")
		public void log() {
			System.out.println("log method");
			
			
		}
	
		
		@Test(dependsOnMethods={"reg","log"})
		public void home() {
			
			System.out.println("home method");
		}
	
	
	

}
