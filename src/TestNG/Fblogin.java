package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
@Parameters({"un","pswd"})
public class Fblogin {
	ChromeDriver driver;
	String url=("https://www.facebook.com");
	
	@BeforeTest
	public void browseropen(String a)
	{
	driver= new ChromeDriver();
	driver.get(url);
	
	}
@Test
public void load()
{
driver.findElement(By.xpath("//*[@id=\"email\"]"));
driver.findElement(By.xpath("//*[@id=\"pass\"]"));
driver.findElement(By.name("login")).click();
}
}
