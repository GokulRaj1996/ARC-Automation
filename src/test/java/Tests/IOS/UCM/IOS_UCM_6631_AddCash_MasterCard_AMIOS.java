package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6631_AddCash_MasterCard_AMIOS;
import Report.ReportManager;

public class IOS_UCM_6631_AddCash_MasterCard_AMIOS extends BaseTest {

	UCM_6631_AddCash_MasterCard_AMIOS AddCash_MasterCard_AMIOS;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		AddCash_MasterCard_AMIOS = new UCM_6631_AddCash_MasterCard_AMIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AddCash_MasterCard_AMIOS",scriptname);
			AddCash_MasterCard_AMIOS.AddCash_MasterCard_AMIOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddCash_MasterCard_AMIOS",
					"Error on AddCash_MasterCard_AMIOS: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
