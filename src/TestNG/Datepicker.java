package TestNG;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datepicker {

	ChromeDriver driver;
	String url="https://demo.automationtesting.in/Datepicker.html";
	
	@BeforeTest
	public void test1()
	{
	driver= new ChromeDriver();
	driver.get(url);		
	}
	@Test
	public void test2()
	{
		String expectedmonth="july 2026";
		driver.findElement(By.xpath("//*[@id=\"datepicker1\"]")).click();
		while(true)
		{
			String monthtext=driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div")).getText();
			if(monthtext.equals(expectedmonth))
			{
				System.out.println(monthtext);
				break;
			}
			else
			{
				driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]")).click();
			
			}
		}
	List<WebElement> datelist= driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));
	for(WebElement dateelement:datelist)
	{
		String date=dateelement.getText();
		if(date.equals("9"))
		{
			dateelement.click();
			break;
		}
	}
		
		
		
		
		
		
		
		
		
	}
	
	
}
