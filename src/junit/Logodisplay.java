package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Logodisplay {
	
	ChromeDriver driver;
	String url=("https://register.rediff.com/register/register.php?FormName=user_details");
	@Before
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get(url);
	}
	@Test
	public void logo()
	{
	
	}
	

}
