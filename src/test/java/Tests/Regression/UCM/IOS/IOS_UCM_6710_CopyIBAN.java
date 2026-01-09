package Tests.Regression.UCM.IOS;

import Pages.Superapp.IOS.CashOverviewPage;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.TopBar;
import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class IOS_UCM_6710_CopyIBAN extends BaseTest {

	@Test(description = "IOS_UCM_6710_CopyIBAN")
	public void WithdrawCash_ARC_ARB() {
		String scriptName = this.getClass().getSimpleName();
		try {
			Report.ReportManager.CreateResultFile("IOS_UCM_6710_CopyIBAN", scriptName);
			new HomePage(driver).clickOnTotalCash();
			new CashOverviewPage(driver).verifyOnCopyIbanBtn();
			new TopBar(driver).clickOnBackBtn();
			BaseTest.executionStatus="Success";
			Report.ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			Report.ReportManager.LogResult("micFail", "CopyIBAN ",
					"Error on CopyIBAN : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
