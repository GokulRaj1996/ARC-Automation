package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6585_WithdrawCash_AM_ARBIOS;
import Report.ReportManager;

public class IOS_UCM_6585_WithdrawCash_AM_ARBIOS extends BaseTest {

	UCM_6585_WithdrawCash_AM_ARBIOS  WithdrawCash_AM_ARBIOS ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		WithdrawCash_AM_ARBIOS  = new UCM_6585_WithdrawCash_AM_ARBIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("WithdrawCash_AM_ARBIOS ",scriptname);
			WithdrawCash_AM_ARBIOS.WithdrawCash_AM_ARB();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "WithdrawCash_AM_ARBIOS ",
					"Error on WithdrawCash_AM_ARBIOS : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
