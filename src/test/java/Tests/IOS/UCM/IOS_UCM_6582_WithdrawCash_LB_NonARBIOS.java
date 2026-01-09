package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6582_WithdrawCash_LB_NonARBIOS;
import Report.ReportManager;

public class IOS_UCM_6582_WithdrawCash_LB_NonARBIOS extends BaseTest {

	UCM_6582_WithdrawCash_LB_NonARBIOS  WithdrawCash_LB_NonARBIOS ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		WithdrawCash_LB_NonARBIOS  = new UCM_6582_WithdrawCash_LB_NonARBIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("WithdrawCash_LB_NonARBIOS ",scriptname);
			WithdrawCash_LB_NonARBIOS.WithdrawCash_LB_NonARB();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "WithdrawCash_LB_NonARBIOS ",
					"Error on WithdrawCash_LB_NonARBIOS : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
