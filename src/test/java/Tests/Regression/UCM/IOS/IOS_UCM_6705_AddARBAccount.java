package Tests.Regression.UCM.IOS;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class IOS_UCM_6705_AddARBAccount extends BaseTest {

	AddAccount  AddAccount ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		AddAccount  = new AddAccount(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			Report.ReportManager.CreateResultFile("IOS_UCM_6705_AddARBAccount",scriptname);
			AddAccount.AddAccount("ARB", "SA81 8000 0204 6080 1536 7919","0");
			Report.ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			Report.ReportManager.LogResult("micFail", "AddARBAccount ",
					"Error on AddARBAccount : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
