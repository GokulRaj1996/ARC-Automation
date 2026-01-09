package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.ReportingPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29017_Generate_GainLoss_ReportIOS extends BaseTest {

	

	@Test(priority = 1)
	public void GenerateGainLossReport() {
		String scriptName = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Generate_Gain_LossReport",scriptName);
			new Footer(driver).clickOnDiscover();
			new DiscoverPage(driver)
					.clickOnSaudiMarketTab()
					.clickOnSaudiReporting();
			new ReportingPage(driver)
					.gainLossReport();
			new TopBar(driver)
					.clickOnBackBtn()
					.clickOnBackBtn();
			new Footer(driver)
					.clickOnHome();
			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify Generate Gain Loss Report",
					"Error on Generate Gain LossRepor: /n" + e.getMessage());
			e.printStackTrace();

		}

	}

}
