package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6577_WithdrawCash_ARC_NonARBIOS;
import Report.ReportManager;

public class IOS_UCM_6577_WithdrawCash_ARC_NonARBIOS extends BaseTest {

	UCM_6577_WithdrawCash_ARC_NonARBIOS  WithdrawCash_ARC_NonARBIOS ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		WithdrawCash_ARC_NonARBIOS  = new UCM_6577_WithdrawCash_ARC_NonARBIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("WithdrawCash_ARC_NonARBIOS ",scriptname);
			WithdrawCash_ARC_NonARBIOS.WithdrawCash_ARC_NonARB();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "WithdrawCash_ARC_NonARBIOS ",
					"Error on WithdrawCash_ARC_NonARBIOS : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
