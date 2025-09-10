package driverFactory;

import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;
import org.testng.annotations.Test;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import commonFunctions.CustomerPage;
import commonFunctions.SupplierPage;
import util.AppUtil;
import util.ExcelFileUtil;

public class AppTest extends AppUtil{
	String fileinputpath = "./DataTables/ERPData.xlsx";
	String fileoutputpath = "./DataTables/supplierResults.xlsx";
	String fileoutputpath1 = "./DataTables/customerResults.xlsx";
	ExtentReports reports;
	ExtentTest logger;
	@Test(enabled = true,priority=0)
	public void verifysupplier()throws Throwable
	{
		reports = new ExtentReports("./target/ERP/supplier.html");
		logger = reports.startTest("Supplier");
		//create object for Excelfileutil class
		ExcelFileUtil xl = new ExcelFileUtil(fileinputpath);
		int rc = xl.getRowCount("supplierdata");
		Reporter.log("No of rows::"+rc,true);
		logger.log(LogStatus.INFO, "No of rows are::"+rc);
		for(int i=1;i<=rc;i++)
		{
			String sname = xl.getcellData("supplierdata", i, 0);
			String address = xl.getcellData("supplierdata", i, 1);
			String city = xl.getcellData("supplierdata", i, 2);
			String country = xl.getcellData("supplierdata", i, 3);
			String cperson = xl.getcellData("supplierdata", i, 4);
			String pnumber = xl.getcellData("supplierdata", i, 5);
			String email = xl.getcellData("supplierdata", i, 6);
			String mnumber = xl.getcellData("supplierdata", i, 7);
			String notes = xl.getcellData("supplierdata", i, 8);
			SupplierPage sup = PageFactory.initElements(driver, SupplierPage.class);
			boolean res = sup.add_supplier(sname, address, city, country, cperson, pnumber, email, mnumber, notes);
			logger.log(LogStatus.INFO,sname+" "+address+" "+city+" 	"+country+" "+cperson+" "+pnumber+" "+email+" 				"+mnumber+" "+notes);
			if(res)
			{
				xl.setCelldata("supplierdata", i, 9, "Pass", fileoutputpath1);
				logger.log(LogStatus.PASS, "Add supplier Success");
			}
			else
			{
				xl.setCelldata("supplierdata", i, 9, "Fail", fileoutputpath1);
				logger.log(LogStatus.FAIL, "Add supplier Unsuccess");
			}
		}
		reports.endTest(logger);
		reports.flush();
	}
	@Test (enabled = true,priority=1)
	public void validateCustomer() throws Throwable
	{
		reports = new ExtentReports("./target/ERP/customer.html");
		ExcelFileUtil xl = new ExcelFileUtil(fileinputpath);
		int rc = xl.getRowCount("customerdata");
		Reporter.log("No of rows in Customer Sheet "+rc,true);
		for(int i=1;i<=rc;i++)
		{
			logger = reports.startTest("validateCustomer");
			String cname=xl.getcellData("customerdata", i, 0);
			String address=xl.getcellData("customerdata", i, 1);
			String city=xl.getcellData("customerdata", i, 2);
			String country=xl.getcellData("customerdata", i, 3);
			String cperson=xl.getcellData("customerdata", i, 4);
			String pnumber=xl.getcellData("customerdata", i, 5);
			String email=xl.getcellData("customerdata", i, 6);
			String mnumber=xl.getcellData("customerdata", i, 7);
			String notes=xl.getcellData("customerdata", i, 8);
			logger.log(LogStatus.INFO, cname+" "+address+" 	"+city+" "+country+" "+cperson+" "+pnumber+" "+email+" 	"+mnumber+" "+notes);
			CustomerPage cus = PageFactory.initElements(driver, CustomerPage.class);
			boolean res = cus.add_customer(cname, address, city, country, cperson, pnumber, email, mnumber, notes);
			if(res)
			{
				xl.setCelldata("customerdata", i, 9, "Pass", fileoutputpath1);
				logger.log(LogStatus.PASS, "customer Added 	Success");
			}
			else
			{
				xl.setCelldata("customerdata", i, 9, "Fail", fileoutputpath1);
				logger.log(LogStatus.FAIL, "customer Added UnSuccess");
			}
		}
		reports.endTest(logger);
		reports.flush();
	}

}
