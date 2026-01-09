package Tests.Android.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.Android.UCM_6632_AddCash_MasterCard_AM;
import Report.ReportManager;

public class Android_UCM_6632_AddCash_MasterCard_AM extends BaseTest {

	UCM_6632_AddCash_MasterCard_AM AddCash_MasterCard_AM;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		AddCash_MasterCard_AM = new UCM_6632_AddCash_MasterCard_AM(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AddCash_MasterCard_AM",scriptname);
			AddCash_MasterCard_AM.AddCash_MasterCard_AM();
			BaseTest.executionStatus="Success";
			ReportManager.LogResult("micPass", "AddCash_MasterCard_AM", "AddCash_MasterCard_AM");
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddCash_MasterCard_AM",
					"Error on AddCash_MasterCard_AM: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
