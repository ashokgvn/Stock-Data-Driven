package commonFunctions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.WebElement;

public class AdminLoginpage {
	WebDriver driver;
	//constructor for invoking webdriver methods
	public AdminLoginpage(WebDriver dr)
	{
		this.driver=dr;
	}
	//define OR for Admin Login
	@FindBy(xpath = "//input[@id='username']")
	WebElement ObjUser;
	@FindBy(xpath = "//input[@id='password']")
	WebElement Objpass;
	@FindBy(xpath = "//button[@id='btnsubmit']")
	WebElement ObjLogin;
	//method for login
	public void adminLogin(String user,String pass)
	{
		ObjUser.clear();
		ObjUser.sendKeys(user);
		Objpass.clear();
		Objpass.sendKeys(pass);
		ObjLogin.click();
	}
}
