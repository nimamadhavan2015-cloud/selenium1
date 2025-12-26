package junit;



import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Responsecodes {

	ChromeDriver driver;
	String url= "https://www.google.com";
	@Test
	public void test() throws URISyntaxException, MalformedURLException, IOException  
	{
	URI ob = new URI(url);
	  HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
	  con.connect();
	  int code= con.getResponseCode();
			  System.out.println(code);
	  
	  
	  
	  
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
