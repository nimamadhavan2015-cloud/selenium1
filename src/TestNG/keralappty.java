package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class keralappty {
	WebDriver driver;


@BeforeTest
public void setup()
{
	driver= new ChromeDriver();
	driver.get("https://keralaproperty.in/");

}
@Test
public void test1()
{
	driver.findElement(By.xpath("/html/body/header/div[1]/div/a[1]")).click();
	driver.findElement(By.xpath("//*[@id=\"ulogin\"]")).sendKeys("abc856@gmail.com");
	driver.findElement(By.xpath("//*[@id=\"upass\"]")).sendKeys("Nima@09071997");
	driver.findElement(By.xpath("//*[@id=\"sub_logbtn\"]")).click();
	driver.findElement(By.xpath("/html/body/header/div[2]/div/a[2]")).click();
	
}
}
