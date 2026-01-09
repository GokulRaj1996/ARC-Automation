package Tests.Android.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.Android.UCM_6538_CopyVIBAN;
import Report.ReportManager;

public class Android_UCM_6538_CopyVIBAN extends BaseTest {

	UCM_6538_CopyVIBAN  CopyVIBAN ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void CopyVIBAN() {
		
		CopyVIBAN  = new UCM_6538_CopyVIBAN(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("CopyVIBAN ",scriptname);
			CopyVIBAN.CopyIBAN();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "CopyVIBAN ",
					"Error on CopyVIBAN : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
