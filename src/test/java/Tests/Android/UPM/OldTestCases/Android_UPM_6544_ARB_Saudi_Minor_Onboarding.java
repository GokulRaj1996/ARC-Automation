package Tests.Android.UPM.OldTestCases;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UPM.OldPages.UPM_6544_ARB_Saudi_Minor_Onboarding;
import Report.ReportManager;

public class Android_UPM_6544_ARB_Saudi_Minor_Onboarding extends BaseTest {

	UPM_6544_ARB_Saudi_Minor_Onboarding ARB_Minor_Onboarding;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void EditPersonalData() {
		
		ARB_Minor_Onboarding = new UPM_6544_ARB_Saudi_Minor_Onboarding(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("ARB_Minor_Onboarding",scriptname);
			ARB_Minor_Onboarding.ARBSaudiMinorOnboarding();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ARB_Minor_Onboarding",
					"Error on NonARB_Onboarding: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
