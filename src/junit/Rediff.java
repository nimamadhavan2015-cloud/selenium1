package junit;

import org.junit.Before;
import org.junit.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Rediff {
	ChromeDriver driver;
	String baseurl = "https://register.rediff.com/register/register.php?FormName=user_details";
	@Before
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get(baseurl);
	}
	
	@Test
	public void dropdown()
	{
		
	WebElement day= driver.findElement(By.xpath("//select[contains(@name,'DOB_Day')]"));
	Select daydetails= new Select(day);
	daydetails.selectByValue("09");
	WebElement month= driver.findElement(By.xpath("//select[contains(@name,'DOB_Month')]"));
	Select monthdetails= new Select(month);
	monthdetails.selectByValue("july");
	WebElement year= driver.findElement(By.xpath("//select[contains(@name,'DOB_Year')]"));
	Select yeardetails = new Select(year);
	yeardetails.selectByValue("1997");
	
	
	
	
	
	
	}	

}
