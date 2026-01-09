package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6572_WithdrawCash_ARC_ARBIOS;
import Report.ReportManager;

public class IOS_UCM_6572_WithdrawCash_ARC_ARBIOS extends BaseTest {

	UCM_6572_WithdrawCash_ARC_ARBIOS  WithdrawCash_ARC_ARB ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		WithdrawCash_ARC_ARB  = new UCM_6572_WithdrawCash_ARC_ARBIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("WithdrawCash_ARC_ARBIOS ",scriptname);
			WithdrawCash_ARC_ARB.WithdrawCash_ARC_ARB();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "WithdrawCash_ARC_ARBIOS ",
					"Error on WithdrawCash_ARC_ARBIOS : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
