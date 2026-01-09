package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_369_LiquidatePortfolioToVerifyWhetherConfirmationMessageAppearsAfterSelectLiquidatePortfolio extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_369_LiquidatePortfolioToVerifyWhetherConfirmationMessageAppearsAfterSelectLiquidatePortfolio() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_369_LiquidatePortfolioToVerifyWhetherConfirmationMessageAppearsAfterSelectLiquidatePortfolio";
		try {
			ReportManager.CreateResultFile("ASW_369_LiquidatePortfolioToVerifyWhetherConfirmationMessageAppearsAfterSelectLiquidatePortfolio",scriptname);
			loginPage.switchToSIT();
			loginPage.enterUsername(JsonReaderutils.getValueByKey("Testdata","validUsername"));
			loginPage.enterPassword(JsonReaderutils.getValueByKey("Testdata","validPassword"));
			loginPage.clickLoginWithoutVerification();
			landingPage.clickPortfoliosTab();

			portFoliosPage.clickSaudiPortFolios();
			portFoliosPage.clickSaudiPortFoliosThreeDot();
			portFoliosPage.clickOnLiquidatePortfolioMenu();
			portFoliosPage.verifyLiquidateProfilePage();
			portFoliosPage.verifyConfirmationMessagesLiquidateProfilePage();



			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_369_LiquidatePortfolioToVerifyWhetherConfirmationMessageAppearsAfterSelectLiquidatePortfolio",
					"Error on ASW_369_LiquidatePortfolioToVerifyWhetherConfirmationMessageAppearsAfterSelectLiquidatePortfolio: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
