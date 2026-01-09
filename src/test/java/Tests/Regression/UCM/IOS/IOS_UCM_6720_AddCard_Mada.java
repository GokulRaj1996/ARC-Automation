package Tests.Regression.UCM.IOS;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.AddCard;
import Report.ReportManager;

public class IOS_UCM_6720_AddCard_Mada extends BaseTest {

	AddCard  AddCard ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void AddCard_Master() {
		
		AddCard  = new AddCard(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("IOS_UCM_6720_AddCard_Mada",scriptname);
			AddCard.AddCard("Mada");
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Android_UCM_6721_AddCard_Master ",
					"Error on AddCard : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
