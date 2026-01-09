package Tests.Android.Sanity;

import Pages.Superapp.Android.GenerateReportsPage;
import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReport;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_16405_Generate_Stock_Transaction_Report extends BaseTest {

	SuperAppLogin superapplogin;
	ReportManager ReportManager;
	//ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReport generatereport;
		GenerateReportsPage reportsPage;
	@Test(priority = 1)
	public void GenerateLocalTransactionReport() {
		superapplogin = new SuperAppLogin(driver);
		ReportManager = new ReportManager(driver);
		//generatereport = new ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReport(driver);
		reportsPage=new GenerateReportsPage(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Local_Market_Transaction",scriptname);
			reportsPage.localmarkettrans("Order_Search", "Default");
			BaseTest.executionStatus="Success";
		//	ReportManager.navigatetoHome();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify Generate Local Market Transaction report",
					"Error on Generate Local Market Transaction report: /n" + e.getMessage());
			e.printStackTrace();

		}

	}

}
