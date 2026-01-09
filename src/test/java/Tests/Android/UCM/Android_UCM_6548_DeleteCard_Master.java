package Tests.Android.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.Android.UCM_6548_DeleteCard_Master;
import Report.ReportManager;

public class Android_UCM_6548_DeleteCard_Master extends BaseTest {

	UCM_6548_DeleteCard_Master  DeleteCard ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		DeleteCard  = new UCM_6548_DeleteCard_Master(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("DeleteCard ",scriptname);
			DeleteCard.DeleteCard_Master();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "DeleteCard ",
					"Error on DeleteCard : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
