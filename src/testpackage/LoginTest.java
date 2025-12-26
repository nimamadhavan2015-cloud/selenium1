package testpackage;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import Basepkg.baseclass;
import Pagepkg.Loginpage;


public class LoginTest extends baseclass {
	
@Test


public void titleverification()
{
	Loginpage ob = new Loginpage(driver);
	String actualtitle=ob.titleVerification();
	Assert.assertEquals(actualtitle, "Facebook","Title mismatch");
	
}
public void logintest()
{
Loginpage ob = new Loginpage(driver);
ob.setValues("abv12@gmail.com", "asd152");
ob.loginClick();
}
public void logoTest()
{
	Loginpage ob = new Loginpage(driver);
	boolean logo=ob.logodisplay();
	Assert.assertTrue(logo);
}

}