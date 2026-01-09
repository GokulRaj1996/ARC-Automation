package Tests.Android.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.Android.UCM_6638_AddCash_Visa_IB_AED;
import Report.ReportManager;

public class Android_UCM_6638_AddCash_Visa_IB_AED extends BaseTest {

	UCM_6638_AddCash_Visa_IB_AED AddCash_Visa_IB_AED;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		AddCash_Visa_IB_AED = new UCM_6638_AddCash_Visa_IB_AED(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AddCash_Visa_IB_AED",scriptname);
			AddCash_Visa_IB_AED.AddCash_Visa_IB_AED();;
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddCash_Visa_IB_AED",
					"Error on AddCash_Visa_IB_AED: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
