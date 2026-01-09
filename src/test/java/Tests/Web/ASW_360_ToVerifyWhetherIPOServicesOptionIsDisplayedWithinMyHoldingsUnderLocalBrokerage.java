package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_360_ToVerifyWhetherIPOServicesOptionIsDisplayedWithinMyHoldingsUnderLocalBrokerage extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_360_ToVerifyWhetherIPOServicesOptionIsDisplayedWithinMyHoldingsUnderLocalBrokerage() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_360_ToVerifyWhetherIPOServicesOptionIsDisplayedWithinMyHoldingsUnderLocalBrokerage";
		try {
			ReportManager.CreateResultFile("ASW_360_ToVerifyWhetherIPOServicesOptionIsDisplayedWithinMyHoldingsUnderLocalBrokerage",scriptname);
			loginPage.switchToSIT();
			loginPage.enterUsername(JsonReaderutils.getValueByKey("Testdata","validUsername"));
			loginPage.enterPassword(JsonReaderutils.getValueByKey("Testdata","validPassword"));
			loginPage.clickLoginWithoutVerification();
			landingPage.clickPortfoliosTab();

			portFoliosPage.clickSaudiPortFolios();
			portFoliosPage.clickSaudiPortFoliosThreeDot();
			portFoliosPage.verifyIPOServicesDisplayed();


			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_360_ToVerifyWhetherIPOServicesOptionIsDisplayedWithinMyHoldingsUnderLocalBrokerage",
					"Error on ASW_360_ToVerifyWhetherIPOServicesOptionIsDisplayedWithinMyHoldingsUnderLocalBrokerage: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
