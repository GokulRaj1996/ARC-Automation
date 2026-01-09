package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_384_LiquidatePortfolioToVerifyWhenUserClickOnViewOrders extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_384_LiquidatePortfolioToVerifyWhenUserClickOnViewOrders() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_384_LiquidatePortfolioToVerifyWhenUserClickOnViewOrders";
		try {
			ReportManager.CreateResultFile("ASW_384_LiquidatePortfolioToVerifyWhenUserClickOnViewOrders",scriptname);
//			loginPage.switchToSIT();
//			loginPage.enterUsername(JsonReaderutils.getValueByKey("Testdata","validUsername"));
//			loginPage.enterPassword(JsonReaderutils.getValueByKey("Testdata","validPassword"));
//			loginPage.clickLoginWithoutVerification();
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
			portFoliosPage.verifyWarningMessageOnClickingYesAfterNo();
			portFoliosPage.clickOnYesOnConfirm();
			portFoliosPage.verifySuccessMessageOnYesAfterNo();

			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_384_LiquidatePortfolioToVerifyWhenUserClickOnViewOrders",
					"Error on ASW_384_LiquidatePortfolioToVerifyWhenUserClickOnViewOrders: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
