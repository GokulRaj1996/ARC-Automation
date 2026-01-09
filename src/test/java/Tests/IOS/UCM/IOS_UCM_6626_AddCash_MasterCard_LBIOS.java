package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6626_AddCash_MasterCard_LBIOS;
import Report.ReportManager;

public class IOS_UCM_6626_AddCash_MasterCard_LBIOS extends BaseTest {

	UCM_6626_AddCash_MasterCard_LBIOS AddCash_MasterCard_LBIOS;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		AddCash_MasterCard_LBIOS = new UCM_6626_AddCash_MasterCard_LBIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AddCash_MasterCard_LBIOS",scriptname);
			AddCash_MasterCard_LBIOS.AddCash_MasterCard_LBIOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddCash_MasterCard_LBIOS",
					"Error on AddCash_MasterCard_LBIOS: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
