package Tests.Android.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.Android.UCM_6636_AddCash_Visa_IB_USD;
import Report.ReportManager;

public class Android_UCM_6636_AddCash_Visa_IB_USD extends BaseTest {

	UCM_6636_AddCash_Visa_IB_USD AddCash_Visa_IB_USD;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		AddCash_Visa_IB_USD = new UCM_6636_AddCash_Visa_IB_USD(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AddCash_Visa_IB_USD",scriptname);
			AddCash_Visa_IB_USD.AddCash_Visa_IB_USD();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddCash_Visa_IB_USD",
					"Error on AddCash_Visa_IB_USD: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
