package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6586_WithdrawCash_AM_NonARBIOS;
import Report.ReportManager;

public class IOS_UCM_6586_WithdrawCash_AM_NonARBIOS extends BaseTest {

	UCM_6586_WithdrawCash_AM_NonARBIOS  WithdrawCash_AM_NonARBIOS ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		WithdrawCash_AM_NonARBIOS  = new UCM_6586_WithdrawCash_AM_NonARBIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("WithdrawCash_AM_NonARBIOS ",scriptname);
			WithdrawCash_AM_NonARBIOS.WithdrawCash_AM_NonARB();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "WithdrawCash_AM_NonARBIOS ",
					"Error on WithdrawCash_AM_NonARBIOS : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
