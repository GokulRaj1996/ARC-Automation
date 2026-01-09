package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_378_LiquidatePortfolioToVerifyWhenUserClickOnCancelButtonAfterSelectingHoldings extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_378_LiquidatePortfolioToVerifyWhenUserClickOnCancelButtonAfterSelectingHoldings() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_378_LiquidatePortfolioToVerifyWhenUserClickOnCancelButtonAfterSelectingHoldings";
		try {
			ReportManager.CreateResultFile("ASW_378_LiquidatePortfolioToVerifyWhenUserClickOnCancelButtonAfterSelectingHoldings",scriptname);
			loginPage.switchToSIT();
			loginPage.enterUsername(JsonReaderutils.getValueByKey("Testdata","validUsername"));
			loginPage.enterPassword(JsonReaderutils.getValueByKey("Testdata","validPassword"));
			loginPage.clickLoginWithoutVerification();
			landingPage.clickPortfoliosTab();

			portFoliosPage.clickSaudiPortFolios();
			portFoliosPage.clickSaudiPortFoliosThreeDot();
			portFoliosPage.clickOnLiquidatePortfolioMenu();
			portFoliosPage.verifyLiquidateProfilePage();
			portFoliosPage.clickOnNoLiquidatePortfolio();

			portFoliosPage.clickOnFirstMarketPrice();
			portFoliosPage.selectLimitPrice();
			portFoliosPage.verifyUpdateQuantity("1");
			portFoliosPage.verifyStocksSelectDeselect();
			portFoliosPage.clickOnFirstStock();

			portFoliosPage.clickOnYesAfterNo();
			portFoliosPage.clickOnCancelAndVerifyPortfolioPage();


			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_378_LiquidatePortfolioToVerifyWhenUserClickOnCancelButtonAfterSelectingHoldings",
					"Error on ASW_378_LiquidatePortfolioToVerifyWhenUserClickOnCancelButtonAfterSelectingHoldings: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
