package Tests.Android.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.Android.UCM_6643_AddCash_Master_IB_SAR;
import Report.ReportManager;

public class Android_UCM_6643_AddCash_Master_IB_SAR extends BaseTest {

	UCM_6643_AddCash_Master_IB_SAR AddCash_Visa_IB_SAR;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		AddCash_Visa_IB_SAR = new UCM_6643_AddCash_Master_IB_SAR(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AddCash_Visa_IB_SAR",scriptname);
			AddCash_Visa_IB_SAR.AddCash_Visa_IB_SAR();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddCash_Visa_IB_SAR",
					"Error on AddCash_Visa_IB_SAR: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
