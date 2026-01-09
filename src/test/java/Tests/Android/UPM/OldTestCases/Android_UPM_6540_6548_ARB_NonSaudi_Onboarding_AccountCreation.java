package Tests.Android.UPM.OldTestCases;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UPM.OldPages.Subscribe_International_Market;
import Pages.UPM.OldPages.Subscribe_Investment_Fund;
import Pages.UPM.OldPages.Subscribe_LocalMarket;
import Pages.UPM.OldPages.UPM_6540_ARB_NonSaudi_Onboarding;
import Report.ReportManager;

public class Android_UPM_6540_6548_ARB_NonSaudi_Onboarding_AccountCreation extends BaseTest {

	UPM_6540_ARB_NonSaudi_Onboarding ARBNonSaudiOnboarding;
	Subscribe_International_Market SubscribeIntMarket;
	Subscribe_Investment_Fund SubscribeInvestmentFund;
	Subscribe_LocalMarket SubscribeLocalMarket;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void EditPersonalData() {
		
		ARBNonSaudiOnboarding = new UPM_6540_ARB_NonSaudi_Onboarding(driver);
		SubscribeIntMarket = new Subscribe_International_Market(driver);
		SubscribeInvestmentFund = new Subscribe_Investment_Fund(driver);
		SubscribeLocalMarket = new Subscribe_LocalMarket(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("ARBNonSaudiOnboarding",scriptname);
			ARBNonSaudiOnboarding.ARBNonSaudiOnboarding();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ARBNonSaudiOnboarding",
					"Error on ARBNonSaudiOnboarding: /n" + e.getMessage());
			e.printStackTrace();

		}
		try {
			ReportManager.CreateResultFile("Android_UPM_6574_ARB_NonSaudi_SubscribeIntMarket", "Android_UPM_6574_ARB_NonSaudi_SubscribeIntMarket");
			SubscribeIntMarket.SubscribeInternationalMarket();
			ReportManager.TestCaseExecutiveSummary();
			//afterMethod();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "SubscribeIntMarket",
					"Error on SubscribeIntMarket: /n" + e.getMessage());
			e.printStackTrace();

		}
		try {
			ReportManager.CreateResultFile("Android_UPM_6558_ARB_NonSaudi_SubscribeLocalMarket","Android_UPM_6558_ARB_NonSaudi_SubscribeLocalMarket");
			SubscribeLocalMarket.SubscribeLocalMarket();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "SubscribeInvestmentFund",
					"Error on SubscribeInvestmentFund: /n" + e.getMessage());
			e.printStackTrace();

		}
		try {
			ReportManager.CreateResultFile("Android_UPM_6564_ARB_NonSaudi_SubscribeInvestmentFund","Android_UPM_6564_ARB_NonSaudi_SubscribeInvestmentFund");
			SubscribeInvestmentFund.SubscribeInvestmentFund();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "SubscribeInvestmentFund",
					"Error on SubscribeInvestmentFund: /n" + e.getMessage());
			e.printStackTrace();

		}
		

	}
}
