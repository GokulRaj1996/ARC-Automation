package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6637_AddCash_Visa_IB_AED_IOS;
import Report.ReportManager;

public class IOS_UCM_6637_AddCash_VisaCard_IB_AED_IOS extends BaseTest {

	UCM_6637_AddCash_Visa_IB_AED_IOS AddCash_Visa_IB_AED_IOS;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		AddCash_Visa_IB_AED_IOS = new UCM_6637_AddCash_Visa_IB_AED_IOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AddCash_Visa_IB_AED_IOS",scriptname);
			AddCash_Visa_IB_AED_IOS.AddCash_Visa_IB_AED_IOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddCash_Visa_IB_AED_IOS",
					"Error on AddCash_Visa_IB_AED_IOS: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
