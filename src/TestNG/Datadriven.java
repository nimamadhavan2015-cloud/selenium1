package TestNG;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datadriven {
	ChromeDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
	}
	
	@Test
	public void test() throws IOException
	{
	FileInputStream f= new FileInputStream("https://d.docs.live.net/74EB1D82D76F25C8/Desktop/Book1.xlsx");
	XSSFWorkbook wb= new XSSFWorkbook(f);
	XSSFSheet sh= wb.getSheet("sheet 1");
	int row= sh.getLastRowNum();
	for(int i=1; i<=row;i++)
	{
		String un=sh.getRow(i).getCell(0).getStringCellValue();
		String pswd= sh.getRow(i).getCell(1).getStringCellValue();
		System.out.println("email"+un);
		System.out.println("password"+pswd);
		driver.get("https://www.facebook.com");
		driver.findElement(By.name("email")).clear();
		driver.findElement(By.name("email")).sendKeys(un);
		driver.findElement(By.name(pswd)).clear();
		driver.findElement(By.name(pswd)).sendKeys(pswd);
		String login = null;
		driver.findElement(By.name(login)).click();
		
				
			
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
	
		
		
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	

}
