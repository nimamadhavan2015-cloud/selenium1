package TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Fileupload {
ChromeDriver driver;
String url="https://demo.guru99.com/test/upload/";
@BeforeTest
public void setup()
{
	driver= new ChromeDriver();
	driver.get(url);
}

@Test
public void upload()

{
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	WebElement e= driver.findElement(By.xpath("//*[@id=\"uploadfile_0\"]"));
	e.sendKeys("C:\\Users\\USER\\OneDrive\\Documents\\REDBUS  Manel Project.pdf");
	driver.findElement(By.xpath("//*[@id=\"terms\"]")).click();
	driver.findElement(By.xpath("//*[@id=\"submitbutton\"]")).click();
}





}
