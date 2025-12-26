package TestNG;



import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Whatsapplogin {
	
	
	ChromeDriver driver;
	String url= "https://www.hotstar.com/in/home";
	
	@BeforeTest
	public void login()
	{

		driver=new ChromeDriver();
		driver.get(url);
	}
	
	@Test
	public void test1()
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//*[@id=\"afeffca2b04e4adcb98bcb7bf7e12b62\"]/div/div/div/span/img")).click();
		 driver.findElement(By.xpath("//*[@id=\"page-container\"]/div/div[2]/aside/nav/div[2]")).click();
	    WebElement g= driver.findElement(By.xpath("//*[@id=\"searchBar\"]"));
	    g.sendKeys("thriller films");
	    g.click();
	}
	
	
	
	
	
	
	
	

}
