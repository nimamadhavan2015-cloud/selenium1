package TestNG;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Listpgm {
	
	WebDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://www.youtube.com/");
		
	}
	@Test
	public void test()
	{
		System.out.println(driver.getTitle());
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://keralaproperty.in/");
		System.out.println(driver.getTitle());
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.rediff.com/");
	ArrayList<String>	list= new ArrayList<> (driver.getWindowHandles());
		driver.switchTo().window(list.get(0));
	}
	

}
