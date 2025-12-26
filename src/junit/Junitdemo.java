package junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Junitdemo {
	ChromeDriver driver;
	String baseurl= "https://www.facebook.com";
	@Before
	public void SetUp()
	{
		driver = new ChromeDriver();
		driver.get(baseurl);
	}
    @Test
    public void titleverification()
    {
    String actualtitle= driver.getTitle();
    String excepted= "facebook";
    if (actualtitle.equals(excepted))
    {
    	System.out.println("pass");
    }
    else
    {
    	System.out.println("fail");
    }
    }
	@Test
	public void contentverification()
	{
		String src = driver.getPageSource();
		String expcontnt= "create";
		if(src.contains(expcontnt))
		{
			System.out.println("content is present");
		}
		else
		{
			System.out.println("not prsent");
		}
	}
	@After
	public void teardown()
	{
		driver.quit();
	}
	
	
	
	
	
	
}