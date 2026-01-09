package Tests.Android.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.Android.UCM_6547_AddCard;
import Report.ReportManager;

public class Android_UCM_6547_AddCard extends BaseTest {

	UCM_6547_AddCard  AddCard ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		AddCard  = new UCM_6547_AddCard(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AddCard ",scriptname);
			AddCard.AddCard();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddCard ",
					"Error on AddCard : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
