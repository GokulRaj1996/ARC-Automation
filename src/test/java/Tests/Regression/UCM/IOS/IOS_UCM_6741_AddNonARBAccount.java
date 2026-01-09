package Tests.Regression.UCM.IOS;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class IOS_UCM_6741_AddNonARBAccount extends BaseTest {

	AddAccount  AddAccount ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void AddNonARBAccount() {
		
		AddAccount  = new AddAccount(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			Report.ReportManager.CreateResultFile("IOS_UCM_6741_AddNonARBAccount",scriptname);
			AddAccount.AddAccount("NonARB", "SA78 1000 0011 1000 8034 6505","3");
			Report.ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddARBAccount ",
					"Error on AddARBAccount : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
