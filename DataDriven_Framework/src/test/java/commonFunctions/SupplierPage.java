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

public class SupplierPage {
	WebDriver driver;
	public SupplierPage(WebDriver driver)
	{
		this.driver=driver;
	}
	//Define OR for Supplier Module
	@FindBy(xpath = "(//a[starts-with(text(),'Suppliers')])[2]")
	WebElement supplier_Link;
	@FindBy(xpath = "(//span[@data-caption='Add'])[1]")
	WebElement Add_ClickIcon;
	@FindBy(xpath = "//input[@id='x_Supplier_Number']")
	WebElement Supplier_Number;
	@FindBy(xpath = "//input[@id='x_Supplier_Name']")
	WebElement Supplier_Name;
	@FindBy(xpath = "//textarea[@id='x_Address']")
	WebElement Supplier_Address;
	@FindBy(xpath = "//input[@id='x_City']")
	WebElement Supplier_city;
	@FindBy(xpath = "//input[@id='x_Country']")
	WebElement Supplier_country;
	@FindBy(xpath = "(//input[@id='x_Contact_Person'])[1]")
	WebElement Supplier_contactPerson;
	@FindBy(xpath = "//input[@id='x_Phone_Number']")
	WebElement Supplier_Phonenumber;
	@FindBy(xpath = "//input[@id='x__Email']")
	WebElement Supplier_Email;
	@FindBy(xpath = "//input[@id='x_Mobile_Number']")
	WebElement Supplier_MobNumber;
	@FindBy(xpath = "//textarea[@id='x_Notes']")
	WebElement Supplier_Notes;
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
	@FindBy(xpath = "//table[@class='table ewTable']/tbody/tr[1]/td[6]/div/span/span")
	WebElement Webtable;
	//method for add supplier
	public boolean add_supplier(String sname,String address,String city,String country,String cperson,
			String pnumber,String email,String mnumber,String notes) throws Throwable
	{
		Actions ac = new Actions(driver);
		ac.moveToElement(supplier_Link).click().perform();
		WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//wait until add + icon is clickable
		mywait.until(ExpectedConditions.elementToBeClickable(Add_ClickIcon));
		ac.moveToElement(Add_ClickIcon).click().perform();
		//wait until supplier number textbox visible
		mywait.until(ExpectedConditions.visibilityOf(Supplier_Number));
		//capture supplier number into one variable
		String Exp_data = Supplier_Number.getAttribute("value");
		this.Supplier_Name.sendKeys(sname);
		this.Supplier_Address.sendKeys(address);
		this.Supplier_city.sendKeys(city);
		this.Supplier_country.sendKeys(country);
		this.Supplier_contactPerson.sendKeys(cperson);
		this.Supplier_Phonenumber.sendKeys(pnumber);
		this.Supplier_Email.sendKeys(email);
		this.Supplier_MobNumber.sendKeys(mnumber);
		this.Supplier_Notes.sendKeys(notes);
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
		//capture suppliernumber cell data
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
