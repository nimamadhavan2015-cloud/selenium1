package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Google {
ChromeDriver driver;
String url =("https://www.google.com/search");
@Before
public void googleopen()
{
	driver = new ChromeDriver();
	driver.get(url);
}
@Test
public void search()
{
	driver.findElement(By.name("q")).sendKeys("book");
}
}
