package Tests.Regression.UCM.Android;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.AddCard;
import Report.ReportManager;

public class Android_UCM_6718_AddCard_Master extends BaseTest {

	AddCard  AddCard ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void AddCard_Master() {
		
		AddCard  = new AddCard(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UCM_6718_AddCard_Master",scriptname);
			AddCard.AddCard("Master");
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Android_UCM_6718_AddCard_Master ",
					"Error on AddCard : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
