package commonFunctions;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AdminLogoutpage {
@FindBy(xpath="(//a[starts-with(text(),' Logout')])[2]")
WebElement click_Logout;
public void adminLogout()
{
	click_Logout.click();
}
}
