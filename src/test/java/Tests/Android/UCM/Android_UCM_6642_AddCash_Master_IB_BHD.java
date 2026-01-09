package Tests.Android.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.Android.UCM_6642_AddCash_Master_IB_BHD;
import Report.ReportManager;

public class Android_UCM_6642_AddCash_Master_IB_BHD extends BaseTest {

	UCM_6642_AddCash_Master_IB_BHD AddCash_Visa_IB_BHD;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		AddCash_Visa_IB_BHD = new UCM_6642_AddCash_Master_IB_BHD(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AddCash_Visa_IB_BHD",scriptname);
			AddCash_Visa_IB_BHD.AddCash_Master_IB_BHD();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddCash_Visa_IB_BHD",
					"Error on AddCash_Visa_IB_BHD: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
