package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_368_LiquidatePortfolioToVerifyWhetherUserIsAbleToSelectLiquidatePortfolioFromActionMenu extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_368_LiquidatePortfolioToVerifyWhetherUserIsAbleToSelectLiquidatePortfolioFromActionMenu() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_368_LiquidatePortfolioToVerifyWhetherUserIsAbleToSelectLiquidatePortfolioFromActionMenu";
		try {
			ReportManager.CreateResultFile("ASW_368_LiquidatePortfolioToVerifyWhetherUserIsAbleToSelectLiquidatePortfolioFromActionMenu",scriptname);
			loginPage.switchToSIT();
			loginPage.enterUsername(JsonReaderutils.getValueByKey("Testdata","validUsername"));
			loginPage.enterPassword(JsonReaderutils.getValueByKey("Testdata","validPassword"));
			loginPage.clickLoginWithoutVerification();
			landingPage.clickPortfoliosTab();

			portFoliosPage.clickSaudiPortFolios();
			portFoliosPage.clickSaudiPortFoliosThreeDot();
			portFoliosPage.clickOnLiquidatePortfolioMenu();
			portFoliosPage.verifyLiquidateProfilePage();



			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_368_LiquidatePortfolioToVerifyWhetherUserIsAbleToSelectLiquidatePortfolioFromActionMenu",
					"Error on ASW_368_LiquidatePortfolioToVerifyWhetherUserIsAbleToSelectLiquidatePortfolioFromActionMenu: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
