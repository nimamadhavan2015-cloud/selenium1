package Pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"email\"]")
	WebElement fbEmailField;
	
	@FindBy(xpath="//*[@id=\"pass\"]")
	WebElement fbPswdField;
	
	@FindBy(name="login")
	WebElement fbLoginButton;
	
	@FindBy(xpath="//*[@id=\"content\"]/div/div/div/div[1]/div/img")
	WebElement fbLogo;
	
	public Loginpage(WebDriver driver ) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
public void setValues(String email, String pswd)
{
	fbEmailField.sendKeys(email);
	fbPswdField.sendKeys(pswd);
}
public void loginClick()
{
	fbLoginButton.click();
}
public String titleVerification() 
{
	return driver.getTitle();
}
public boolean logodisplay()
{
	return fbLogo.isDisplayed();
}





	

}
