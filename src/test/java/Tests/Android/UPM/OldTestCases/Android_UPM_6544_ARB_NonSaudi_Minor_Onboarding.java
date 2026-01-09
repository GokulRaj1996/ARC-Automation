package Tests.Android.UPM.OldTestCases;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UPM.OldPages.UPM_6544_ARB_NonSaudi_Minor_Onboarding;
import Report.ReportManager;

public class Android_UPM_6544_ARB_NonSaudi_Minor_Onboarding extends BaseTest {

	UPM_6544_ARB_NonSaudi_Minor_Onboarding NonSaudi_Minor_Onboarding;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void EditPersonalData() {
		
		NonSaudi_Minor_Onboarding = new UPM_6544_ARB_NonSaudi_Minor_Onboarding(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("NonSaudi_Minor_Onboarding",scriptname);
			NonSaudi_Minor_Onboarding.ARBNonSaudiMinorOnboarding();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "NonSaudi_Minor_Onboarding",
					"Error on NonSaudi_Minor_Onboarding: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
