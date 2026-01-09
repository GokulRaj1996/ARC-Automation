package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_370_LiquidatePortfolioToVerifyWhenUserClickOnYesLiquidateEntirePortfolio extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_370_LiquidatePortfolioToVerifyWhenUserClickOnYesLiquidateEntirePortfolio() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_370_LiquidatePortfolioToVerifyWhenUserClickOnYesLiquidateEntirePortfolio";
		try {
			ReportManager.CreateResultFile("ASW_370_LiquidatePortfolioToVerifyWhenUserClickOnYesLiquidateEntirePortfolio",scriptname);
//			loginPage.switchToSIT();
//			loginPage.enterUsername(JsonReaderutils.getValueByKey("Testdata","validUsername"));
//			loginPage.enterPassword(JsonReaderutils.getValueByKey("Testdata","validPassword"));
//			loginPage.clickLoginWithoutVerification();
			landingPage.clickFundsTab();
			Thread.sleep(3000);
			landingPage.clickPortfoliosTab();

			portFoliosPage.clickSaudiPortFolios();
			portFoliosPage.clickSaudiPortFoliosThreeDot();
			portFoliosPage.clickOnLiquidatePortfolioMenu();
			portFoliosPage.verifyLiquidateProfilePage();
			portFoliosPage.clickOnYesLiquidatePortfolio();
			portFoliosPage.verifySuccessMessagesLiquidateProfilePage();

			BaseTest.executionStatus = "Success";

			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_370_LiquidatePortfolioToVerifyWhenUserClickOnYesLiquidateEntirePortfolio",
					"Error on ASW_370_LiquidatePortfolioToVerifyWhenUserClickOnYesLiquidateEntirePortfolio: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
