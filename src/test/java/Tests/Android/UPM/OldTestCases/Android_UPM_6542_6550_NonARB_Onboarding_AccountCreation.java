package Tests.Android.UPM.OldTestCases;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UPM.OldPages.Subscribe_International_Market;
import Pages.UPM.OldPages.Subscribe_Investment_Fund;
import Pages.UPM.OldPages.Subscribe_LocalMarket;
import Pages.UPM.OldPages.UPM_6542_NonARB_Onboarding;
import Report.ReportManager;

public class Android_UPM_6542_6550_NonARB_Onboarding_AccountCreation extends BaseTest {

	UPM_6542_NonARB_Onboarding NonARB_Onboarding;
	Subscribe_International_Market SubscribeIntMarket;
	Subscribe_Investment_Fund SubscribeInvestmentFund;
	Subscribe_LocalMarket SubscribeLocalMarket;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void EditPersonalData() {
		
		NonARB_Onboarding = new UPM_6542_NonARB_Onboarding(driver);
		SubscribeIntMarket = new Subscribe_International_Market(driver);
		SubscribeInvestmentFund = new Subscribe_Investment_Fund(driver);
		
		SubscribeLocalMarket = new Subscribe_LocalMarket(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("NonARB_Onboarding",scriptname);
			NonARB_Onboarding.NonARBOnboarding();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "NonARB_Onboarding",
					"Error on NonARB_Onboarding: /n" + e.getMessage());
			e.printStackTrace();

		}
		try {
			ReportManager.CreateResultFile("Android_UPM_6577_NonARB_SubscribeIntMarket", "Android_UPM_6577_NonARB_SubscribeIntMarket");
			SubscribeIntMarket.SubscribeInternationalMarket();
			ReportManager.TestCaseExecutiveSummary();
			//afterMethod();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "SubscribeIntMarket",
					"Error on SubscribeIntMarket: /n" + e.getMessage());
			e.printStackTrace();

		}
		try {
			ReportManager.CreateResultFile("Android_UPM_6562_NonARB_SubscribeLocalMarket","Android_UPM_6562_NonARB_SubscribeLocalMarket");
			SubscribeLocalMarket.SubscribeLocalMarket();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "SubscribeInvestmentFund",
					"Error on SubscribeInvestmentFund: /n" + e.getMessage());
			e.printStackTrace();

		}
		try {
			ReportManager.CreateResultFile("Android_UPM_6567_NonARB_SubscribeInvestmentFund","Android_UPM_6567_NonARB_SubscribeInvestmentFund");
			SubscribeInvestmentFund.SubscribeInvestmentFund();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "SubscribeInvestmentFund",
					"Error on SubscribeInvestmentFund: /n" + e.getMessage());
			e.printStackTrace();

		}
	}
}
