package TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class task {
	
	ChromeDriver driver;
	String url="https://www.rediff.com/";
	@BeforeTest
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get(url);
	}
	
	@Test
	public void test1()
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebElement l= driver.findElement(By.xpath("/html/body/div[1]/div/div[1]/a/img"));
		l.isDisplayed();
		if(l.isDisplayed())
		{
		System.out.println("logo is displayed");	
		}
		else
		{
			System.out.println("logo is not displayed");
		}
	}
	
@Test
public void test2()
{
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
WebElement m= driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[9]/div/label[1]/input"));
if(m.isSelected())
{
	System.out.println("selected");
}
else
{
	System.out.println("notselected");
}
}


}
