package Tests.Android.UCM;

import Pages.UCM.Android.UCM_6531_AddARBAccount;
import Tests.BaseTest;
import org.testng.annotations.Test;

import Report.ReportManager;

public class Android_UCM_6531_AddARBAccount extends BaseTest {

	UCM_6531_AddARBAccount AddARBAccount ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void AddARBAccount() {
		
		AddARBAccount  = new UCM_6531_AddARBAccount(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AddARBAccount ",scriptname);
			AddARBAccount.AddAccount();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddARBAccount ",
					"Error on AddARBAccount : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
