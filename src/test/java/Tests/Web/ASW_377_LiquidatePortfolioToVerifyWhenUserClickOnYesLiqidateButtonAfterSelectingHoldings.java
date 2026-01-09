package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_377_LiquidatePortfolioToVerifyWhenUserClickOnYesLiqidateButtonAfterSelectingHoldings extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_377_LiquidatePortfolioToVerifyWhenUserClickOnYesLiqidateButtonAfterSelectingHoldings() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_377_LiquidatePortfolioToVerifyWhenUserClickOnYesLiqidateButtonAfterSelectingHoldings";
		try {
			ReportManager.CreateResultFile("ASW_377_LiquidatePortfolioToVerifyWhenUserClickOnYesLiqidateButtonAfterSelectingHoldings",scriptname);
//			loginPage.switchToSIT();
//			loginPage.enterUsername(JsonReaderutils.getValueByKey("Testdata","validUsername"));
//			loginPage.enterPassword(JsonReaderutils.getValueByKey("Testdata","validPassword"));
//			loginPage.clickLoginWithoutVerification();
//			landingPage.clickFundsTab();
//			Thread.sleep(2000);
			landingPage.clickPortfoliosTab();

			portFoliosPage.clickSaudiPortFolios();
			portFoliosPage.clickSaudiPortFoliosThreeDot();
			portFoliosPage.clickOnLiquidatePortfolioMenu();
			portFoliosPage.verifyLiquidateProfilePage();
			portFoliosPage.clickOnNoLiquidatePortfolio();
//			landingPage.clickFundsTab();
//			Thread.sleep(2000);
			landingPage.clickPortfoliosTab();
			portFoliosPage.clickOnFirstMarketPrice();
			portFoliosPage.selectLimitPrice();
			portFoliosPage.verifyUpdateQuantity("1");
			portFoliosPage.verifyStocksSelectDeselect();
			portFoliosPage.clickOnFirstStock();

			portFoliosPage.clickOnYesAfterNo();
			portFoliosPage.verifyWarningMessageOnClickingYesAfterNo();
			portFoliosPage.clickOnYesOnConfirm();
			portFoliosPage.verifySuccessMessageOnYesAfterNo();
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_377_LiquidatePortfolioToVerifyWhenUserClickOnYesLiqidateButtonAfterSelectingHoldings",
					"Error on ASW_377_LiquidatePortfolioToVerifyWhenUserClickOnYesLiqidateButtonAfterSelectingHoldings: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
