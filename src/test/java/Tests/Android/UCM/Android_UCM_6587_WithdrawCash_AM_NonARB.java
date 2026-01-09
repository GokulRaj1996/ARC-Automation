package Tests.Android.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.Android.UCM_6587_WithdrawCash_AM_NonARB;
import Report.ReportManager;

public class Android_UCM_6587_WithdrawCash_AM_NonARB extends BaseTest {

	UCM_6587_WithdrawCash_AM_NonARB WithdrawCash_AM_NonARB;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		WithdrawCash_AM_NonARB = new UCM_6587_WithdrawCash_AM_NonARB(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			Report.ReportManager.CreateResultFile("WithdrawCash_AM_NonARB",scriptname);
			WithdrawCash_AM_NonARB.WithdrawCash_AM_NonARB();
			Report.ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			Report.ReportManager.LogResult("micFail", "WithdrawCash_AM_NonARB",
					"Error on WithdrawCash_AM_NonARB: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
