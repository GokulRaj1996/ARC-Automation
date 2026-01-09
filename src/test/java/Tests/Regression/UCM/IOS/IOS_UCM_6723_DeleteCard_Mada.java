package Tests.Regression.UCM.IOS;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class IOS_UCM_6723_DeleteCard_Mada extends BaseTest {

	DeleteCard  DeleteCard ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void DeleteCard() {
		
		DeleteCard  = new DeleteCard(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			Report.ReportManager.CreateResultFile("IOS_UCM_6723_DeleteCard_Mada",scriptname);
			DeleteCard.DeleteCard("Mada");
			Report.ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Android_UCM_6722_DeleteCard_Mada",
					"Error on Android_UCM_6722_DeleteCard_Mada: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
