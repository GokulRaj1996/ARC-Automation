package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_381_LiquidatePortfolioToVerifyWhenUserClickOnBackToPortfolioButton extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_381_LiquidatePortfolioToVerifyWhenUserClickOnBackToPortfolioButton() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_381_LiquidatePortfolioToVerifyWhenUserClickOnBackToPortfolioButton";
		try {
			ReportManager.CreateResultFile("ASW_381_LiquidatePortfolioToVerifyWhenUserClickOnBackToPortfolioButton",scriptname);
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
			portFoliosPage.verifyWarningMessageOnClickingYesAfterNo();
			portFoliosPage.clickOnYesOnConfirm();
			portFoliosPage.verifySuccessMessageOnYesAfterNo();
			portFoliosPage.verifyLiquidateProfilePage();

			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_381_LiquidatePortfolioToVerifyWhenUserClickOnBackToPortfolioButton",
					"Error on ASW_381_LiquidatePortfolioToVerifyWhenUserClickOnBackToPortfolioButton: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
