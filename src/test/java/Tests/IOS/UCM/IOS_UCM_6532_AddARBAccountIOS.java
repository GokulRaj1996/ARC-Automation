package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6532_AddARBAccountIOS;
import Report.ReportManager;

public class IOS_UCM_6532_AddARBAccountIOS extends BaseTest {

	UCM_6532_AddARBAccountIOS  AddARBAccount ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void AddARBAccountIOS() {
		
		AddARBAccount  = new UCM_6532_AddARBAccountIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AddARBAccountIOS ",scriptname);
			AddARBAccount.AddARBAccountIOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddARBAccountIOS ",
					"Error on AddARBAccountIOS : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
