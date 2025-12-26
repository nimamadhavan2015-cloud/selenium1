package TestNG;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Fileuploadrobotclass {
	ChromeDriver driver;
	String url="https://www.ilovepdf.com/";
	
	@BeforeTest
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get(url);
	}
	
	@Test
	public void fileupload() throws AWTException
	{
		driver.findElement(By.xpath("/html/body/header/nav/div[1]/ul[1]/li[1]/a")).click();
		driver.findElement(By.xpath("//*[@id=\"pickfiles\"]")).click();
		fileUpload("C:\\Users\\USER\\Downloads\\Test Scenarios .pdf");
	}

	private void fileUpload(String file) throws AWTException {
		StringSelection selection= new StringSelection(file);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);
		Robot robot= new Robot();
		robot.delay(2000);
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.delay(2000);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
