package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6534_EditARBAccountIOS;
import Report.ReportManager;

public class IOS_UCM_6534_EditARBAccountIOS extends BaseTest {

	UCM_6534_EditARBAccountIOS EditARBAccoun ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void EditARBAccountIOS() {
		
		EditARBAccoun  = new UCM_6534_EditARBAccountIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("EditARBAccountIOS",scriptname);
			EditARBAccoun.EditARBAccountIOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "EditARBAccountIOS ",
					"Error on EditARBAccountIOS : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
