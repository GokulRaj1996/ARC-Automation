package Tests.Regression.UCM.Android;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class Android_UCM_6706_EditAccount extends BaseTest {

	EditAccount  EditAccount ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		EditAccount  = new EditAccount(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UCM_6706_EditAccount",scriptname);
			EditAccount.Edit_Accounts("ARB", "ARBTest","0");// .AddAccount("ARB", "SA46 8000 0204 6080 1527 2325");
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "EditAccount ",
					"Error on EditAccount : /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}
