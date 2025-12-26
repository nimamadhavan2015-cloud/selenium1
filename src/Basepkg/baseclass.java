package Basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import Pagepkg.Loginpage;

public class baseclass {
	public static WebDriver driver;
	//public static LoginPage ob
	
	
	@BeforeTest
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
	}
	//@BeforeMethod
//	public void bfrmthd()
//	{
//	Loginpage ob = new Loginpage(driver);
	//}

}
