package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6536_DeleteARBAccountIOS;
import Report.ReportManager;

public class IOS_UCM_6536_DeleteARBAccountIOS extends BaseTest {

	UCM_6536_DeleteARBAccountIOS  DeleteARBAccount ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		DeleteARBAccount  = new UCM_6536_DeleteARBAccountIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("DeleteARBAccountIOS ",scriptname);
			DeleteARBAccount.DeleteARBAccountIOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "DeleteARBAccountIOS ",
					"Error on DeleteARBAccountIOS : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
