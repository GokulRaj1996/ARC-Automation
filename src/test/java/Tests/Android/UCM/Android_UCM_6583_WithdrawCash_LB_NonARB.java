package Tests.Android.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.Android.UCM_6583_WithdrawCash_LB_NonARB;
import Report.ReportManager;

public class Android_UCM_6583_WithdrawCash_LB_NonARB extends BaseTest {

	UCM_6583_WithdrawCash_LB_NonARB WithdrawCash_LB_NonARB;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		WithdrawCash_LB_NonARB = new UCM_6583_WithdrawCash_LB_NonARB(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			Report.ReportManager.CreateResultFile("WithdrawCash_LB_NonARB",scriptname);
			WithdrawCash_LB_NonARB.WithdrawCash_LB_NonARB();
			Report.ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			Report.ReportManager.LogResult("micFail", "WithdrawCash_LB_NonARB",
					"Error on WithdrawCash_LB_NonARB: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
