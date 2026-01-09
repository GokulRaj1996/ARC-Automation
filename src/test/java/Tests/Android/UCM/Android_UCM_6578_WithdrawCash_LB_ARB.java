package Tests.Android.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.Android.UCM_6578_WithdrawCash_LB_ARB;
import Report.ReportManager;

public class Android_UCM_6578_WithdrawCash_LB_ARB extends BaseTest {

	UCM_6578_WithdrawCash_LB_ARB WithdrawCash_LB_ARB;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		WithdrawCash_LB_ARB = new UCM_6578_WithdrawCash_LB_ARB(driver);
		ReportManager = new ReportManager(driver);
		String scriptName = this.getClass().getSimpleName();
		try {
			Report.ReportManager.CreateResultFile("WithdrawCash_LB_ARB",scriptName);
			WithdrawCash_LB_ARB.WithdrawCash_LB_ARB();
			Report.ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			Report.ReportManager.LogResult("micFail", "WithdrawCash_LB_ARB",
					"Error on WithdrawCash_LB_ARB: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
