package Tests.Android.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.Android.UCM_6629_AddCash_Visa_LB;
import Report.ReportManager;

public class Android_UCM_6629_AddCash_Visa_LB extends BaseTest {

	UCM_6629_AddCash_Visa_LB AddCash_Visa_LB;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		AddCash_Visa_LB = new UCM_6629_AddCash_Visa_LB(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AddCash_Visa_LB",scriptname);
			AddCash_Visa_LB.AddCash_Visa_LB();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddCash_Visa_LB",
					"Error on AddCash_Visa_LB: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
