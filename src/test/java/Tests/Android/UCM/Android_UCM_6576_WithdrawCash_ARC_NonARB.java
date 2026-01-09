package Tests.Android.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.Android.UCM_6576_WithdrawCash_ARC_NonARB;
import Report.ReportManager;

public class Android_UCM_6576_WithdrawCash_ARC_NonARB extends BaseTest {

	UCM_6576_WithdrawCash_ARC_NonARB WithdrawCash_ARC_NonARB;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		WithdrawCash_ARC_NonARB = new UCM_6576_WithdrawCash_ARC_NonARB(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			Report.ReportManager.CreateResultFile("WithdrawCash_ARC_NonARB",scriptname);
			WithdrawCash_ARC_NonARB.WithdrawCash_ARC_NonARB();
			Report.ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			Report.ReportManager.LogResult("micFail", "WithdrawCash_ARC_NonARB",
					"Error on WithdrawCash_ARC_ARB: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
