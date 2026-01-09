package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6617_AddCash_ARB_IBIOS;
import Report.ReportManager;

public class IOS_UCM_6617_AddCash_ARB_IBIOS extends BaseTest {

	UCM_6617_AddCash_ARB_IBIOS AddCash_ARB_IBIOS;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		AddCash_ARB_IBIOS = new UCM_6617_AddCash_ARB_IBIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AddCash_ARB_IBIOS",scriptname);
			AddCash_ARB_IBIOS.AddCash_ARB_IBIOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddCash_ARB_IBIOS",
					"Error on AddCash_ARB_IBIOS: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
