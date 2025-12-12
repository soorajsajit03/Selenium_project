package Junit_Package;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

import org.junit.Test;

public class RespCode {
	
	String url="https://www.google.com/";
	
	@Test
	public void liktest() throws Exception {
		
		URI ob =new URI(url);
		URL link=ob.toURL();
		HttpURLConnection con=(HttpURLConnection)link.openConnection();
		
		
		int respcode=con.getResponseCode();
		System.out.println("The response code is "+respcode);
		
		
		
	}
	
	
	

}
