package junit;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot {
	ChromeDriver driver;
	String url=("file:///C:/Users/USER/Downloads/alert_example.html");
@Before
public void setup()
{
	driver = new ChromeDriver();
	driver.get(url);
}


@Test
public void screenshot() throws IOException
{
File src= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
FileHandler.copy(src, new File("E://Error1.png"));
WebElement button= driver.findElement(By.xpath("/html/body/input[1]"));
File s= button.getScreenshotAs(OutputType.FILE);
FileHandler.copy(s, new File("./screenshot/buttonscrsht.png"));




}
}
