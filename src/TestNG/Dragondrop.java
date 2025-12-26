package TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Dragondrop {
ChromeDriver driver;
String url="https://demo.guru99.com/test/drag_drop.html";
@BeforeTest
public void open()
{
	driver= new ChromeDriver();
	driver.get(url);
}
@Test
public void dragondrop()
{
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	WebElement debit= driver.findElement(By.xpath("//*[@id=\"g-mainbar\"]/div/div/div/div/div/div/table/tbody/tr/td[1]/h3"));
	WebElement credit = driver.findElement(By.xpath("//*[@id=\"g-mainbar\"]/div/div/div/div/div/div/table/tbody/tr/td[2]/h3"));
	Actions act = new Actions(driver);
	
	
}





}
