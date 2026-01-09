package Tests.Regression.UCM.Android;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class Android_UCM_6742_AddNonARBAccount extends BaseTest {

	AddAccount  AddAccount ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void Add_NonARB_Account() {
		
		AddAccount  = new AddAccount(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UCM_6742_AddNonARBAccount",scriptname);
			AddAccount.AddAccount("NonARB", "SA78 1000 0011 1000 8034 6505","0");
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddARBAccount ",
					"Error on AddARBAccount : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
