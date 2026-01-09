package Tests.Android.UPM.OldTestCases;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UPM.OldPages.Subscribe_International_Market;
import Report.ReportManager;

public class Android_SubscribeIntMarket extends BaseTest {

	Subscribe_International_Market SubscribeIntMarket;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void EditPersonalData() {
		
		SubscribeIntMarket = new Subscribe_International_Market(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("SubscribeIntMarket",scriptname);
			SubscribeIntMarket.SubscribeInternationalMarket();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "SubscribeIntMarket",
					"Error on SubscribeIntMarket: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
