package Tests.Android.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.Android.UCM_6633_AddCash_Visa_AM;
import Report.ReportManager;

public class Android_UCM_6633_AddCash_Visa_AM extends BaseTest {

	UCM_6633_AddCash_Visa_AM AddCash_Visa_AM;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		AddCash_Visa_AM = new UCM_6633_AddCash_Visa_AM(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AddCash_Visa_AM",scriptname);
			AddCash_Visa_AM.AddCash_Visa_AM();
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddCash_Visa_AM",
					"Error on AddCash_Visa_AM: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
