package Tests.Regression.UCM.Android;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.AddCard;
import Report.ReportManager;

public class Android_UCM_6717_AddCard_Visa extends BaseTest {

	AddCard  AddCard ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void AddCard_Visa() {
		
		AddCard  = new AddCard(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UCM_6717_AddCard_Visa",scriptname);
			AddCard.AddCard("Visa");
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Android_UCM_6717_AddCard_Visa ",
					"Error on AddCard : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
