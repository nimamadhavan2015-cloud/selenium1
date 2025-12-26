package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Keralaproperty {
ChromeDriver driver;
String link= "https://keralaproperty.in/";
@Before
public void setup()
{
driver = new ChromeDriver();
driver.get(link);
}
@Test
public void login()
{
	driver.findElement(By.xpath("//input[@name='ulogin']")).sendKeys("abc@gamil.com");
	
}

}
