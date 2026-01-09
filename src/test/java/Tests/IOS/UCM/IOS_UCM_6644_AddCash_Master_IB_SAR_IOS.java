package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6644_AddCash_Master_IB_SAR_IOS;
import Report.ReportManager;

public class IOS_UCM_6644_AddCash_Master_IB_SAR_IOS extends BaseTest {

	UCM_6644_AddCash_Master_IB_SAR_IOS AddCash_Master_IB_SAR_IOS ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		AddCash_Master_IB_SAR_IOS  = new UCM_6644_AddCash_Master_IB_SAR_IOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AddCash_Master_IB_SAR_IOS ",scriptname);
			AddCash_Master_IB_SAR_IOS.AddCash_Master_IB_SAR_IOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddCash_Master_IB_SAR_IOS ",
					"Error on AddCash_Master_IB_SAR_IOS : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
