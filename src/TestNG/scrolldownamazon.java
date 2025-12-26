package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class scrolldownamazon {
	
	WebDriver driver;
    String url="https://www.amazon.com/";
    
    
    @BeforeTest
    public void login()
    {
    	driver= new ChromeDriver();
    	driver.get(url);
    }
    @Test
    public void test()
    {
    	driver.findElement(By.xpath("/html/body/div/div[1]/div[3]/div/div/form/div/div/span/span/button")).click();
    	JavascriptExecutor js=(JavascriptExecutor) driver;
    	js.executeScript("window.scrollBy(0.document.body.scrollHeight)");
    	driver.findElement(By.xpath("//*[@id=\"navFooter\"]/div[1]/div/div[7]/ul/li[7]/a")).click();
    }
}
