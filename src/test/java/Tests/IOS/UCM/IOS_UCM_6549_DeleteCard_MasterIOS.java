package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6549_DeleteCard_MasterIOS;
import Report.ReportManager;

public class IOS_UCM_6549_DeleteCard_MasterIOS extends BaseTest {

	UCM_6549_DeleteCard_MasterIOS  DeleteCard ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void DeleteCard_MasterIOS() {
		
		DeleteCard  = new UCM_6549_DeleteCard_MasterIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("DeleteCard_MasterIOS ",scriptname);
			DeleteCard.DeleteCard_Master();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "DeleteCard_MasterIOS ",
					"Error on DeleteCard_MasterIOS : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
