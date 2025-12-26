package TestNG;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Loginvalidation {

	ChromeDriver driver;
	String url="https://www.incometax.gov.in/iec/foportal/";
	
	@BeforeTest
	public void login()
	{
		driver= new ChromeDriver();
		driver.get(url);
	}
	@Test
	public void validatin()
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//*[@id=\"login\"]/div/a")).click();
		driver.findElement(By.xpath("//*[@id=\"panAdhaarUserId\"]")).sendKeys("FQDPM8270A");
		driver.findElement(By.xpath("//*[@id=\"maincontentid\"]/app-login/div/app-login-page/div/div[2]/div[1]/div[2]/button")).click();
		driver.findElement(By.xpath("//*[@id=\"loginPasswordField\"]")).sendKeys("Nima@1997");
		driver.findElement(By.xpath("//*[@id=\"passwordCheckBox-input\"]")).click();
		String expurl=("https://eportal.incometax.gov.in/iec/foservices/#/dashboard/fileIncomeTaxReturn");
		String actualurl= driver.getCurrentUrl();
		Assert.assertEquals(actualurl, expurl);
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
}
