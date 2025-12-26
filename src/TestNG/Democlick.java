package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;

public class Democlick {
	
	ChromeDriver driver;
	String url=("https://demo.guru99.com/test/simple_context_menu.html");
	
	
	@BeforeTest
	public void click()
	{
	WebElement e=	driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
	
	}
	

}
