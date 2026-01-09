package Tests.Android.Sanity;

import Pages.Superapp.Android.GenerateReportsPage;
import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReport;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_16362_Generate_Cash_Transfer_Report extends BaseTest {

	SuperAppLogin superapplogin;
	ReportManager ReportManager;

GenerateReportsPage reportsPage;
	@Test(priority = 1)
	public void GenerateCashTransferReport() {
				ReportManager = new ReportManager(driver);
		reportsPage = new GenerateReportsPage(driver);

		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Regression_ASA_17205_Geneate Report_CashTransfer", scriptname);
			reportsPage.cashtransfer("Cash_Transfer", "Default");
			BaseTest.executionStatus="Success";
		//	ReportManager.navigatetoHome();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify Cash Transfer report",
					"Error on Generate Cash Transfer report: /n" + e.getMessage());
			e.printStackTrace();

		}

	}

	}

