package commonFunctions;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;

public class CustomerPage {
	WebDriver driver;
	public CustomerPage(WebDriver driver)
	{
		this.driver=driver;
	}
	//Define OR for Customer Module
	@FindBy(xpath = "(//a[starts-with(text(),'Customers')])[2]")
	WebElement Customer_Link;
	@FindBy(xpath = "(//span[@data-caption='Add'])[1]")
	WebElement Add_ClickIcon;
	@FindBy(xpath = "//input[@id='x_Customer_Number']")
	WebElement Customer_Number;
	@FindBy(xpath = "//input[@id='x_Customer_Name']")
	WebElement Customer_Name;
	@FindBy(xpath = "//textarea[@id='x_Address']")
	WebElement Customer_Address;
	@FindBy(xpath = "//input[@id='x_City']")
	WebElement Customer_city;
	@FindBy(xpath = "//input[@id='x_Country']")
	WebElement Customer_country;
	@FindBy(xpath = "//input[@id='x_Contact_Person']")
	WebElement Customer_contactPerson;
	@FindBy(xpath = "//input[@id='x_Phone_Number']")
	WebElement Customer_Phonenumber;
	@FindBy(xpath = "//input[@id='x__Email']")
	WebElement Customer_Email;
	@FindBy(xpath = "//input[@id='x_Mobile_Number']")
	WebElement Customer_MobNumber;
	@FindBy(xpath = "//input[@id='x_Notes']")
	WebElement Customer_Notes;
	@FindBy(id = "btnAction")
	WebElement Click_AddBtn;
	@FindBy(xpath = "//button[normalize-space()='OK!']")
	WebElement Click_ConfirmOk;
	@FindBy(xpath = "(//button[starts-with(text(),'OK')])[6]")
	WebElement click_Alertok;
	@FindBy(xpath = "//span[@data-phrase='SearchBtn']")
	WebElement click_SearchPanel;
	@FindBy(xpath = "//input[@id='psearch']")
	WebElement search_textbox;
	@FindBy(xpath = "//button[@id='btnsubmit']")
	WebElement search_Button;
	@FindBy(xpath = "//table[@class='table ewTable']/tbody/tr[1]/td[5]/div/span/span")
	WebElement Webtable;
	//method for add Customer
	public boolean add_customer(String cname,String address,String city,String country,String cperson,
			String pnumber,String email,String mnumber,String notes) throws Throwable
	{
		Actions ac = new Actions(driver);
		ac.moveToElement(Customer_Link).click().perform();
		WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(20));
		//wait until add + icon is clickable
		mywait.until(ExpectedConditions.elementToBeClickable(Add_ClickIcon));
		ac.moveToElement(Add_ClickIcon).click().perform();
		//wait until customer number textbox visible
		mywait.until(ExpectedConditions.visibilityOf(Customer_Number));
		//capture customer number into one variable
		String Exp_data = Customer_Number.getAttribute("value");
		this.Customer_Name.sendKeys(cname);
		this.Customer_Address.sendKeys(address);
		this.Customer_city.sendKeys(city);
		this.Customer_country.sendKeys(country);
		this.Customer_contactPerson.sendKeys(cperson);
		this.Customer_Phonenumber.sendKeys(pnumber);
		this.Customer_Email.sendKeys(email);
		this.Customer_MobNumber.sendKeys(mnumber);
		this.Customer_Notes.sendKeys(notes);
		this.Click_AddBtn.sendKeys(Keys.ENTER);
		//wait until confirm ok is clickable
		mywait.until(ExpectedConditions.elementToBeClickable(Click_ConfirmOk));
		this.Click_ConfirmOk.click();
		//wait until ok alert clickable
		mywait.until(ExpectedConditions.elementToBeClickable(click_Alertok));
		this.click_Alertok.click();
		mywait.until(ExpectedConditions.visibilityOf(click_SearchPanel));
		if(!search_textbox.isDisplayed())
			//click search panel when search textbox is not displayed
			this.click_SearchPanel.click();
		Thread.sleep(2000);
		this.search_textbox.clear();
		this.search_textbox.sendKeys(Exp_data);
		this.search_Button.click();
		Thread.sleep(2000);
		//capture customernumber cell data
		String Act_Data =Webtable.getText();
		Reporter.log(Exp_data+"  "+Act_Data,true);
		if(Act_Data.equals(Exp_data))
		{
			return true;
		}
		else
		{
			return false;
		}
	}
}
