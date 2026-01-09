package Tests.Android.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.Android.UCM_6575_WithdrawCash_ARC_ARB;
import Report.ReportManager;

public class Android_UCM_6575_WithdrawCash_ARC_ARB extends BaseTest {

	UCM_6575_WithdrawCash_ARC_ARB WithdrawCash_ARC_ARB;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		WithdrawCash_ARC_ARB = new UCM_6575_WithdrawCash_ARC_ARB(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			Report.ReportManager.CreateResultFile("WithdrawCash_ARC_ARB",scriptname);
			WithdrawCash_ARC_ARB.WithdrawCash_ARC_ARB();
			Report.ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			Report.ReportManager.LogResult("micFail", "WithdrawCash_ARC_ARB",
					"Error on WithdrawCash_ARC_ARB: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
