package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6589_AddCash_ARB_ARCIOS;
import Report.ReportManager;

public class IOS_UCM_6589_AddCash_ARB_ARCIOS extends BaseTest {

	UCM_6589_AddCash_ARB_ARCIOS AddCash_ARB_ARCIOS;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		AddCash_ARB_ARCIOS = new UCM_6589_AddCash_ARB_ARCIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AddCash_ARB_ARCIOS",scriptname);
			AddCash_ARB_ARCIOS.AddCash_ARB_ARCIOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddCash_ARB_ARCIOS",
					"Error on AddCash_ARB_ARCIOS: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
