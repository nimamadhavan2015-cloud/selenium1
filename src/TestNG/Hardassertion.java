package TestNG;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;



public class Hardassertion {
	
	ChromeDriver driver;
	String url=("https://www.facebook.com");
	
	@BeforeTest
	public void browseropen()
	{
	driver= new ChromeDriver();
	driver.get(url);
	
	}
	@Test
	public void title()
	{
		String actualtitle= driver.getTitle();
		String exptitle="facebook";
		Assert.assertEquals(actualtitle, exptitle,"titlemismatced");
	}
	
	
	
	

}
