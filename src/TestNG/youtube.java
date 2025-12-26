package TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class youtube {
	
	ChromeDriver driver;
	String url="https://www.youtube.com/";
	@BeforeTest
	public void open()
	{
		driver= new ChromeDriver();
		driver.get(url);
	}
	@Test
	public void play()
	{
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	 WebElement h= driver.findElement(By.xpath("//*[@id=\"center\"]/yt-searchbox/div[1]/form/input"));
	 h.sendKeys("horror films");
	 h.click();
	}
	
	
	
	
	

}
