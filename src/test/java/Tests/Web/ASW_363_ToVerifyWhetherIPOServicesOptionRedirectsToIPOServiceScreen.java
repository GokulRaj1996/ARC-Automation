package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_363_ToVerifyWhetherIPOServicesOptionRedirectsToIPOServiceScreen extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_363_ToVerifyWhetherIPOServicesOptionRedirectsToIPOServiceScreen() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_363_ToVerifyWhetherIPOServicesOptionRedirectsToIPOServiceScreen";
		try {
			ReportManager.CreateResultFile("ASW_363_ToVerifyWhetherIPOServicesOptionRedirectsToIPOServiceScreen",scriptname);
			loginPage.switchToSIT();
			loginPage.enterUsername(JsonReaderutils.getValueByKey("Testdata","validUsername"));
			loginPage.enterPassword(JsonReaderutils.getValueByKey("Testdata","validPassword"));
			loginPage.clickLoginWithoutVerification();
			landingPage.clickPortfoliosTab();

			portFoliosPage.clickSaudiPortFolios();
			portFoliosPage.clickSaudiPortFoliosThreeDot();
			portFoliosPage.clickOnIPOServices();


			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_363_ToVerifyWhetherIPOServicesOptionRedirectsToIPOServiceScreen",
					"Error on ASW_363_ToVerifyWhetherIPOServicesOptionRedirectsToIPOServiceScreen: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
