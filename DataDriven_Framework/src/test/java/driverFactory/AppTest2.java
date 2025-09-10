package driverFactory;

import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import commonFunctions.CustomerPage;
import util.AppUtil;
import util.ExcelFileUtil;

public class AppTest2 extends AppUtil{
String fileinputpath = "./DataTables/ERPData.xlsx";
String fileoutputpath = "./DataTable/customerResults.xlsx";
ExtentReports reports;
ExtentTest logger;
@Test
public void validateCustomer()throws Throwable
{
	reports = new ExtentReports("./target/ERP/customer.html");
	logger = reports.startTest("Customer");
	//create object for excelfileutil class
	ExcelFileUtil xl = new ExcelFileUtil(fileinputpath);
	int rc = xl.getRowCount("customerdata");
	Reporter.log("No of rows are::"+rc,true);
	logger.log(LogStatus.INFO, "No of rows are::"+rc);
	for(int i=1;i<=rc;i++)
	{
		String cname=xl.getcellData("customerdata", i, 0);
		String address=xl.getcellData("customerdata", i, 1);
		String city=xl.getcellData("customerdata", i, 2);
		String country=xl.getcellData("customerdata", i, 3);
		String cperson=xl.getcellData("customerdata", i, 4);
		String pnumber=xl.getcellData("customerdata", i, 5);
		String email=xl.getcellData("customerdata", i, 6);
		String mnumber=xl.getcellData("customerdata", i, 7);
		String notes=xl.getcellData("customerdata", i, 8);
		CustomerPage cup = PageFactory.initElements(driver, CustomerPage.class);
		boolean res = cup.add_customer(cname, address, city, country, cperson, pnumber, email, mnumber, notes);
		logger.log(LogStatus.INFO, cname+" "+address+" "+city+" "+country+" "+cperson+" "+pnumber+" "+email+" "+mnumber+" "+notes);
		if(res)
		{
			xl.setCelldata("customerdata", i, 9, "Pass", fileoutputpath);
			logger.log(LogStatus.PASS, "Add customer Sucess");
		}
		else
		{
			xl.setCelldata("customerdata", i, 9, "Fail", fileoutputpath);
			logger.log(LogStatus.FAIL, "Add customer UnSucess");
		}
		reports.endTest(logger);
		reports.flush();
		
	}
	
}

}


























