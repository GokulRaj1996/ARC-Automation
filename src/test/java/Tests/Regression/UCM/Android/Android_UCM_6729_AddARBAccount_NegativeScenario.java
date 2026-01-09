package Tests.Regression.UCM.Android;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class Android_UCM_6729_AddARBAccount_NegativeScenario extends BaseTest {

	AddAccount  AddAccount ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ADD_ARB_Negative_scenario() {
		
		AddAccount  = new AddAccount(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UCM_6729_AddARBAccount_NegativeScenario",scriptname);
			AddAccount.AddAccount("ARBNegative", "SA90 8000 0204 6080 1523 7971","0");
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddARBAccount ",
					"Error on AddARBAccount : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
