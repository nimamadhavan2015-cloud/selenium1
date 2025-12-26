package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Rediffcheckavaialbilty {
	
	ChromeDriver driver;
	String url=("https://register.rediff.com/register/register.php?FormName=user_details");
	@Before
	
		public void setup()
		{
		driver= new ChromeDriver();
		driver.get(url);
		}
		@Test
		public void availablity()
		{
		WebElement button=	driver.findElement(By.xpath("//input[@value='check availability']"));
		String buttontext=	button.getAttribute("value");
		
		
		
		
	}
}
	
	
	
	
	
	
	


