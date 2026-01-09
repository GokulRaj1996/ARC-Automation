package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6546_AddCardIOS;
import Report.ReportManager;

public class IOS_UCM_6546_AddCardIOS extends BaseTest {

	UCM_6546_AddCardIOS  AddCard ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void AddCardIOS() {
		
		AddCard  = new UCM_6546_AddCardIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AddCardIOS ",scriptname);
			AddCard.AddCard();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddCardIOS ",
					"Error on AddCardIOS : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
