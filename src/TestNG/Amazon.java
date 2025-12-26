package TestNG;

import java.time.Duration;
import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Amazon {
	
	WebDriver driver;


@BeforeTest
public void setup()
{
driver = new ChromeDriver();
driver.get("https://www.amazon.com/");
}
@Test
public void test()
{
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.findElement(By.xpath("/html/body/div/div[1]/div[3]/div/div/form/div/div/span/span/button")).click();
     WebElement h=driver.findElement(By.xpath("//*[@id=\"nav-bb-search\"]"));
     h.sendKeys("iphone");
     h.click();
     driver.findElement(By.xpath("//*[@id=\"nav-bb-searchbar\"]/form/input")).click();
    driver.switchTo().newWindow(WindowType.TAB);
   driver.get("https://www.amazon.com/");
    ArrayList<String>	list= new ArrayList<> (driver.getWindowHandles());
	driver.switchTo().window(list.get(1));
	driver.findElement(By.xpath(""));


}
}
