package Tests.Regression.UCM.Android;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class Android_UCM_6711_CopyIBAN extends BaseTest {

	CopyVIBAN  CopyIBAN ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		CopyIBAN  = new CopyVIBAN(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UCM_6711_CopyIBAN",scriptname);
			CopyIBAN.CopyIBAN();
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "CopyIBAN ",
					"Error on CopyIBAN : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
