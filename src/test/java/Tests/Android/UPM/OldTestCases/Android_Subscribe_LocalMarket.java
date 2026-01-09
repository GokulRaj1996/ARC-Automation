package Tests.Android.UPM.OldTestCases;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UPM.OldPages.Subscribe_LocalMarket;
import Report.ReportManager;

public class Android_Subscribe_LocalMarket extends BaseTest {

	Subscribe_LocalMarket SubscribeLocalMarket;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void EditPersonalData() {
		
		SubscribeLocalMarket = new Subscribe_LocalMarket(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("SubscribeLocalMarket",scriptname);
			SubscribeLocalMarket.SubscribeLocalMarket();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "SubscribeLocalMarket",
					"Error on SubscribeLocalMarket: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
