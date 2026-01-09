package Tests.Regression.UCM.IOS;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class IOS_UCM_6707_EditAccount extends BaseTest {

	EditAccount  EditAccount ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		EditAccount  = new EditAccount(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			Report.ReportManager.CreateResultFile("IOS_UCM_6707_EditAccount",scriptname);
			EditAccount.Edit_Accounts("ARB", "ARBTest","0");// .AddAccount("ARB", "SA46 8000 0204 6080 1527 2325");
			Report.ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			Report.ReportManager.LogResult("micFail", "EditAccount ",
					"Error on EditAccount : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
