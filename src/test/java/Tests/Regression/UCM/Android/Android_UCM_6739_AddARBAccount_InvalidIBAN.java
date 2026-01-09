package Tests.Regression.UCM.Android;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class Android_UCM_6739_AddARBAccount_InvalidIBAN extends BaseTest {

	AddAccount  AddAccount ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void Add_ARB_account_invalidBAN() {
		
		AddAccount  = new AddAccount(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UCM_6739_AddARBAccount_InvalidIBAN",scriptname);
			AddAccount.AddAccount("ARBInvalidIBAN", "SA84 8000 0204 6080 1522 0000","0");
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddARBAccount ",
					"Error on AddARBAccount : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
