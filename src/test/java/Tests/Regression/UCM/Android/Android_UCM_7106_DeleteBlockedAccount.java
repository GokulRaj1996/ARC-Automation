package Tests.Regression.UCM.Android;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class Android_UCM_7106_DeleteBlockedAccount extends BaseTest {

	DeleteAccount  DeleteAccount ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		DeleteAccount  = new DeleteAccount(driver);
		ReportManager = new ReportManager(driver);
		String scriptName = this.getClass().getSimpleName();
		try {
			Report.ReportManager.CreateResultFile("Android_UCM_7106_DeleteBlockedAccount",scriptName);
			DeleteAccount.deleteAccount("ARBInvalidIBAN","0");
			Report.ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			Report.ReportManager.LogResult("micFail", "deleteAccount",
					"Error on deleteAccount : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
