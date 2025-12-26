package TestNG;



import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Santamonica {
	ChromeDriver driver;
	String url=("https://santamonicaedu.in/");
	@BeforeTest
	public void browseropen()
	{
		driver= new ChromeDriver();
		driver.get(url);
	}
@Test
public void logo()
{
	
   WebElement l= driver.findElement(By.xpath("//*[@id=\"logo-img\"]"));
if(l.isDisplayed())
{
	System.out.println("logo is present");
}
else
{
	System.out.println("logo is not present");
}
}
@Test
public void courze()
{
	WebElement c= driver.findElement(By.xpath("//*[@id=\"launchevent\"]/div/div/div[1]/button/span"));
	c.click();
	WebElement g= driver.findElement(By.xpath("//*[@id=\"site-header-menu\"]/div/div/div/div/div/div[3]/div[2]"));
	g.click();
	WebElement f=driver.findElement(By.xpath("//*[@id=\"menu-item-1128\"]/a"));
	f.click();
}
@Test
public void brokenlink() throws MalformedURLException, IOException, URISyntaxException
{
URI ob = new URI(url);
HttpURLConnection con= (HttpURLConnection)ob.toURL().openConnection();
con.connect();
int code= con.getResponseCode();
System.out.println(code);
}
@AfterTest
public void close()
{
	driver.quit();
}




}





