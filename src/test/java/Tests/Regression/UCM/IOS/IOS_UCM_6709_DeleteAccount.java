package Tests.Regression.UCM.IOS;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class IOS_UCM_6709_DeleteAccount extends BaseTest {

	DeleteAccount  DeleteAccount ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void deleteAccount() {
		
		DeleteAccount  = new DeleteAccount(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			Report.ReportManager.CreateResultFile("IOS_UCM_6709_DeleteAccount",scriptname);
			DeleteAccount.deleteAccount("ARBTest","0");
			Report.ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			Report.ReportManager.LogResult("micFail", "deleteAccount",
					"Error on deleteAccount : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
