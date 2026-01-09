package Tests.Android.UPM.OldTestCases;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UPM.OldPages.UPM_6585_ARB_Open_LB_Additional_Portfolio;
import Report.ReportManager;

public class Android_UPM_6588_NonARB_Open_LB_Additional_Portfolio extends BaseTest {

	UPM_6585_ARB_Open_LB_Additional_Portfolio LB_Additional_Portfolio;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void EditPersonalData() {
		
		LB_Additional_Portfolio = new UPM_6585_ARB_Open_LB_Additional_Portfolio(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UPM_6588_LB_Additional_Portfolio",scriptname);
			LB_Additional_Portfolio.RequestNewPortfolio();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Android_UPM_6588_LB_Additional_Portfolio",
					"Error on Android_UPM_6588_LB_Additional_Portfolio: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
