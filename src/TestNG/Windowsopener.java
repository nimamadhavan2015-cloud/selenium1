package TestNG;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Windowsopener {
	WebDriver driver;
	
	@BeforeTest
	public void test1()
	{
		driver= new ChromeDriver();
		driver.get("https://demo.guru99.com/");
	}
@Test
public void test2() {
	
	
	String ParentWindow= driver.getWindowHandle();//current window
	System.out.println("parent window title"+ driver.getTitle());
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.findElement(By.xpath("//*[@id=\"cbox\"]/div/div/div/div/div/div[1]")).click();
	
	Set<String> allWindowHandles= driver.getWindowHandles();
	for(String handle:allWindowHandles)
	{
		if(!handle.equalsIgnoreCase(ParentWindow))
		{
			driver.switchTo().window(handle);
			driver.findElement(By.xpath("/html/body/form/table/tbody/tr[5]/td[2]/input")).sendKeys("nima125@gmail.com");
			driver.close();
		}
		driver.switchTo().window(ParentWindow);
	}
	
}
	
	
}
