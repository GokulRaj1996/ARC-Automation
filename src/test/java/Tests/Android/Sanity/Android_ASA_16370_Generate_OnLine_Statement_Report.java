package Tests.Android.Sanity;

import Pages.Superapp.Android.GenerateReportsPage;
import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReport;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_16370_Generate_OnLine_Statement_Report extends BaseTest {

	SuperAppLogin superapplogin;
	ReportManager ReportManager;
	//ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReport generatereport;
	GenerateReportsPage reportsPage;
	
	@Test(priority = 1)
	public void GenerateOnLineStatementReport() {
		superapplogin = new SuperAppLogin(driver);
		ReportManager = new ReportManager(driver);
		//generatereport = new ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReport(driver);
		reportsPage=new GenerateReportsPage(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Online_Statement",scriptname);
			reportsPage.onlinestatment("Default")
					.datePicker_Search_OnlineStatement();
			BaseTest.executionStatus="Success";
			//ReportManager.navigatetoHome();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify Online Statement Report",
					"Error on GenerateOnline Statement Report: /n" + e.getMessage());
			e.printStackTrace();

		}

	}

}
