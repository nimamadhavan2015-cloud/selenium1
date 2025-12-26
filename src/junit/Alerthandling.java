package junit;

import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerthandling {
	ChromeDriver driver;
	String url="file:///C:/Users/USER/Downloads/alert_example.html";

@Test
public void alert() 
{
	driver.findElement(By.xpath("/html/body/input[1]")).click();
	Alert a= driver.switchTo().alert();
	System.out.println(a.getText());
	a.accept();
	driver.findElement(By.xpath("/html/body/input[2]")).sendKeys("bgj");
	driver.findElement(By.xpath("/html/body/input[3]")).sendKeys("lkm236");
	driver.findElement(By.xpath("/html/body/input[4]")).click();
	
	
	
	
}
}
