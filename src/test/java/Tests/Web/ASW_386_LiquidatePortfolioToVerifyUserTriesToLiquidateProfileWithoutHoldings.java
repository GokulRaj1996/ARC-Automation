package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_386_LiquidatePortfolioToVerifyUserTriesToLiquidateProfileWithoutHoldings extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_386_LiquidatePortfolioToVerifyUserTriesToLiquidateProfileWithoutHoldings() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_386_LiquidatePortfolioToVerifyUserTriesToLiquidateProfileWithoutHoldings";
		try {
			ReportManager.CreateResultFile("ASW_386_LiquidatePortfolioToVerifyUserTriesToLiquidateProfileWithoutHoldings",scriptname);
			loginPage.switchToSIT();
			loginPage.enterUsername(JsonReaderutils.getValueByKey("Testdata","validUsername"));
			loginPage.enterPassword(JsonReaderutils.getValueByKey("Testdata","validPassword"));
			loginPage.clickLoginWithoutVerification();
			landingPage.clickPortfoliosTab();

			portFoliosPage.clickSaudiPortFolios();
			portFoliosPage.clickSaudiPortFoliosThreeDot();
			portFoliosPage.verifyLiquidatePortfolioMenuIsGreyInColor();


			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_386_LiquidatePortfolioToVerifyUserTriesToLiquidateProfileWithoutHoldings",
					"Error on ASW_386_LiquidatePortfolioToVerifyUserTriesToLiquidateProfileWithoutHoldings: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
