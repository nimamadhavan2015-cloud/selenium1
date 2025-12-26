package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {
	
ChromeDriver driver;
String baseurl= ("https://www.facebook.com");
@Before
public void setup()
{
driver= new ChromeDriver();
driver.get(baseurl);
}
@Test
public void buttons()
{
	WebElement email = driver.findElement(By.id("email"));
	email.sendKeys("abc@gmail.com");
	driver.findElement(By.id("pass")).sendKeys("abc@123");
	driver.findElement(By.name("login")).click();
	driver.findElement(By.xpath("//input[@name='email']"));
	
	
	
	
}

}
