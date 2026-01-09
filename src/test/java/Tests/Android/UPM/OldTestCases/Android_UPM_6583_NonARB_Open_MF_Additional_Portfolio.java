package Tests.Android.UPM.OldTestCases;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UPM.OldPages.UPM_6581_ARB_Open_MF_Additional_Portfolio;
import Report.ReportManager;

public class Android_UPM_6583_NonARB_Open_MF_Additional_Portfolio extends BaseTest {

	UPM_6581_ARB_Open_MF_Additional_Portfolio MF_Additional_Portfolio;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void EditPersonalData() {
		
		MF_Additional_Portfolio = new UPM_6581_ARB_Open_MF_Additional_Portfolio(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UPM_6583_MF_Additional_Portfolio",scriptname);
			MF_Additional_Portfolio.ARBOpenMFAdditionalPortfolio();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Android_UPM_6583_MF_Additional_Portfolio",
					"Error on Android_UPM_6588_MF_Additional_Portfolio: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
