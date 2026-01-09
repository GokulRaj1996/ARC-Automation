package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6581_WithdrawCash_LB_ARBIOS;
import Report.ReportManager;

public class IOS_UCM_6581_WithdrawCash_LB_ARBIOS extends BaseTest {

	UCM_6581_WithdrawCash_LB_ARBIOS  WithdrawCash_LB_ARBIOS ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		WithdrawCash_LB_ARBIOS  = new UCM_6581_WithdrawCash_LB_ARBIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("WithdrawCash_LB_ARBIOS ",scriptname);
			WithdrawCash_LB_ARBIOS.WithdrawCash_LB_ARB();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "WithdrawCash_LB_ARBIOS ",
					"Error on WithdrawCash_LB_ARBIOS : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
