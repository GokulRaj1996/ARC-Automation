package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6591_AddCash_MasterCard_ARCIOS;
import Report.ReportManager;

public class IOS_UCM_6591_AddCash_MasterCard_ARCIOS extends BaseTest {

	UCM_6591_AddCash_MasterCard_ARCIOS AddCash_MasterCard_ARCIOS;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		AddCash_MasterCard_ARCIOS = new UCM_6591_AddCash_MasterCard_ARCIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AddCash_MasterCard_ARCIOS",scriptname);
			AddCash_MasterCard_ARCIOS.AddCash_MasterCard_ARCIOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddCash_MasterCard_ARCIOS",
					"Error on AddCash_MasterCard_ARCIOS: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
