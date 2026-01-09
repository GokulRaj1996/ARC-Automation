package Tests.Android.UPM.OldTestCases;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UPM.OldPages.Subscribe_Investment_Fund;
import Report.ReportManager;

public class Android_SubscribeInvestmentFund extends BaseTest {

	Subscribe_Investment_Fund SubscribeInvestmentFund;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void EditPersonalData() {
		
		SubscribeInvestmentFund = new Subscribe_Investment_Fund(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("SubscribeInvestmentFund",scriptname);
			SubscribeInvestmentFund.SubscribeInvestmentFund();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "SubscribeInvestmentFund",
					"Error on SubscribeInvestmentFund: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
