package Tests.Android.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.Android.UCM_6533_EditARBAccount;
import Report.ReportManager;

public class Android_UCM_6533_EditARBAccount extends BaseTest {

	UCM_6533_EditARBAccount EditARBAccoun ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void EditARBAccount() {
		
		EditARBAccoun  = new UCM_6533_EditARBAccount(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("EditARBAccoun ",scriptname);
			EditARBAccoun.ChnageARBNickName();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "EditARBAccoun ",
					"Error on EditARBAccoun : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
