package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6641_AddCash_Master_IB_BHD_IOS;
import Report.ReportManager;

public class IOS_UCM_6641_AddCash_Master_IB_BHD_IOS extends BaseTest {

	UCM_6641_AddCash_Master_IB_BHD_IOS AddCash_Master_IB_BHD_IOS ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		AddCash_Master_IB_BHD_IOS  = new UCM_6641_AddCash_Master_IB_BHD_IOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AddCash_Master_IB_BHD_IOS ",scriptname);
			AddCash_Master_IB_BHD_IOS.AddCash_Master_IB_BHD_IOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddCash_Master_IB_BHD_IOS ",
					"Error on AddCash_Master_IB_BHD_IOS : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
