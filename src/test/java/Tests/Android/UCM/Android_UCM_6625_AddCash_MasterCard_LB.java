package Tests.Android.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.Android.UCM_6625_AddCash_MasterCard_LB;
import Report.ReportManager;

public class Android_UCM_6625_AddCash_MasterCard_LB extends BaseTest {

	UCM_6625_AddCash_MasterCard_LB AddCash_MasterCard_LB;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		AddCash_MasterCard_LB = new UCM_6625_AddCash_MasterCard_LB(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AddCash_MasterCard_LB",scriptname);
			AddCash_MasterCard_LB.AddCash_MasterCard_LB();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddCash_MasterCard_LB",
					"Error on AddCash_MasterCard_LB: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
