package Tests.Regression.UCM.Android;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class Android_UCM_6722_DeleteCard_Master extends BaseTest {

	DeleteCard  DeleteCard ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void DeleteCard() {
		
		DeleteCard  = new DeleteCard(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UCM_6722_DeleteCard_Master",scriptname);
			DeleteCard.DeleteCard("Master");
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Android_UCM_6722_DeleteCard_Master",
					"Error on Android_UCM_6722_DeleteCard_Master : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
