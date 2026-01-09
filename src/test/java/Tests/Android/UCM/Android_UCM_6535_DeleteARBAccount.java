package Tests.Android.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.Android.UCM_6535_DeleteARBAccount;
import Report.ReportManager;

public class Android_UCM_6535_DeleteARBAccount extends BaseTest {

	UCM_6535_DeleteARBAccount  DeleteARBAccount ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void DeleteARBAccount() {
		
		DeleteARBAccount  = new UCM_6535_DeleteARBAccount(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("DeleteARBAccount ",scriptname);
			DeleteARBAccount.DeleteARBAccount();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "DeleteARBAccount ",
					"Error on DeleteARBAccount : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
