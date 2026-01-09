package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_373_LiquidatePortfolioToVerifyWhenUserClickOnNoIWantToSelectHoldings extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_373_LiquidatePortfolioToVerifyWhenUserClickOnNoIWantToSelectHoldings() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_373_LiquidatePortfolioToVerifyWhenUserClickOnNoIWantToSelectHoldings";
		try {
			ReportManager.CreateResultFile("ASW_373_LiquidatePortfolioToVerifyWhenUserClickOnNoIWantToSelectHoldings",scriptname);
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




			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_373_LiquidatePortfolioToVerifyWhenUserClickOnNoIWantToSelectHoldings",
					"Error on ASW_373_LiquidatePortfolioToVerifyWhenUserClickOnNoIWantToSelectHoldings: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
