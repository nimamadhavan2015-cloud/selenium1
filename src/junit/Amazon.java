package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon {
	ChromeDriver driver;
	String baseurl= "https://amazon.in";
	@Before
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get(baseurl);
	}
@Test
public void login() 
{
	driver.findElement(By.xpath("//input[@placeholder='search amazon.id-keywords']")).click();
		
}


}
