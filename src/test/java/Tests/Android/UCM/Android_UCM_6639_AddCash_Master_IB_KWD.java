package Tests.Android.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.Android.UCM_6639_AddCash_Master_IB_KWD;
import Report.ReportManager;

public class Android_UCM_6639_AddCash_Master_IB_KWD extends BaseTest {

	UCM_6639_AddCash_Master_IB_KWD AddCash_Visa_IB_KWD;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		AddCash_Visa_IB_KWD = new UCM_6639_AddCash_Master_IB_KWD(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AddCash_Visa_IB_KWD",scriptname);
			AddCash_Visa_IB_KWD.AddCash_Visa_IB_KWD();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddCash_Visa_IB_KWD",
					"Error on AddCash_Visa_IB_KWD: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
