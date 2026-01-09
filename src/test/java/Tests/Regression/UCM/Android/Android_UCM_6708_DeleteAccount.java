package Tests.Regression.UCM.Android;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class Android_UCM_6708_DeleteAccount extends BaseTest {

	DeleteAccount  DeleteAccount ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		DeleteAccount  = new DeleteAccount(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			Report.ReportManager.CreateResultFile("Android_UCM_6708_DeleteAccount",scriptname);
			DeleteAccount.deleteAccount("ARBTest","0");
			Report.ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			Report.ReportManager.LogResult("micFail", "deleteAccount",
					"Error on deleteAccount : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
