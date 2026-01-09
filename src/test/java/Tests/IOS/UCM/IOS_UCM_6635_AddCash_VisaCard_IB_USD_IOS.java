package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6635_AddCash_VISA_IB_USD_IOS;
import Report.ReportManager;

public class IOS_UCM_6635_AddCash_VisaCard_IB_USD_IOS extends BaseTest {

	UCM_6635_AddCash_VISA_IB_USD_IOS AddCash_VISA_IB_USD_IOS;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		AddCash_VISA_IB_USD_IOS = new UCM_6635_AddCash_VISA_IB_USD_IOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AddCash_VISA_IB_USD_IOS",scriptname);
			AddCash_VISA_IB_USD_IOS.AddCash_VISA_IB_USD_IOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddCash_VISA_IB_USD_IOS",
					"Error on AddCash_VISA_IB_USD_IOS: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
