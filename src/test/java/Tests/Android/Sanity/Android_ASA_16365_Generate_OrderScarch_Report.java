package Tests.Android.Sanity;

import Pages.Superapp.Android.GenerateReportsPage;
import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReport;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_16365_Generate_OrderScarch_Report extends BaseTest {

	SuperAppLogin superapplogin;
	ReportManager ReportManager;
	//ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReport generatereport;
	GenerateReportsPage reportsPage;
	
	@Test(priority = 1)
	public void GenerateOrderScarchReport() {
		
	//	generatereport = new ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReport(driver);
		ReportManager = new ReportManager(driver);
		reportsPage = new GenerateReportsPage(driver);
		String scriptname = this.getClass().getSimpleName();

		try {
			ReportManager.CreateResultFile("Order_Search",scriptname);
			reportsPage.ordersearch("Order_Search", "Default");
			BaseTest.executionStatus="Success";
		//	ReportManager.navigatetoHome();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify Order Search Report",
					"Error on Generate Order Search Report: /n" + e.getMessage());
			e.printStackTrace();

		}

	}

}
