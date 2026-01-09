package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_361_ToVerifyWhetherIPOServicesOptionIsClickable extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_361_ToVerifyWhetherIPOServicesOptionIsClickable() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_361_ToVerifyWhetherIPOServicesOptionIsClickable";
		try {
			ReportManager.CreateResultFile("ASW_361_ToVerifyWhetherIPOServicesOptionIsClickable",scriptname);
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
			ReportManager.LogResult("micFail", "ASW_361_ToVerifyWhetherIPOServicesOptionIsClickable",
					"Error on ASW_361_ToVerifyWhetherIPOServicesOptionIsClickable: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
