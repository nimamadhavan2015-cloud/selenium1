package junit;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Linkcount {
	
	ChromeDriver driver;
	String url =("https://www.google.com/search");
	@Before
	public void googleopen()
	{
		driver = new ChromeDriver();
		driver.get(url);
	}
	
	@Test
	public void linkcount()
	{
	 List<WebElement> li=driver.findElements(By.tagName("a"));
	 System.out.println("number of links="+li.size());
	 for(WebElement element:li)
	 {
	 String link = element.getAttribute("href");
	 String linktext= element.getText();
	 System.out.println(link+"---------------"+linktext);
	
	}
	
	
	
	
	
	}	
	

}
