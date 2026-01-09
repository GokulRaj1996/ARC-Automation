package Tests.Android.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.Android.UCM_6584_WithdrawCash_AM_ARB;
import Report.ReportManager;

public class Android_UCM_6584_WithdrawCash_AM_ARB extends BaseTest {

	UCM_6584_WithdrawCash_AM_ARB WithdrawCash_AM_ARB;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		WithdrawCash_AM_ARB = new UCM_6584_WithdrawCash_AM_ARB(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			Report.ReportManager.CreateResultFile("WithdrawCash_AM_ARB",scriptname);
			WithdrawCash_AM_ARB.WithdrawCash_AM_ARB();
			Report.ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "WithdrawCash_AM_ARB",
					"Error on WithdrawCash_AM_ARB: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
