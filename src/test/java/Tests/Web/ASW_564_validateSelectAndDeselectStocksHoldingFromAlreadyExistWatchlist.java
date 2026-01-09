package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_564_validateSelectAndDeselectStocksHoldingFromAlreadyExistWatchlist extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_564_validateSelectAndDeselectStocksHoldingFromAlreadyExistWatchlist() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_564_validateSelectAndDeselectStocksHoldingFromAlreadyExistWatchlist";
		try {
			ReportManager.CreateResultFile("ASW_564_validateSelectAndDeselectStocksHoldingFromAlreadyExistWatchlist",scriptname);
			loginPage.switchToSIT();
			loginPage.enterUsername(JsonReaderutils.getValueByKey("Testdata","validUsername"));
			loginPage.enterPassword(JsonReaderutils.getValueByKey("Testdata","validPassword"));
			loginPage.clickLoginWithoutVerification();
			landingPage.clickPortfoliosTab();

			portFoliosPage.clickSaudiPortFolios();
			portFoliosPage.clickSaudiPortFoliosThreeDot();
			portFoliosPage.clickAddHoldingToWatchList();
portFoliosPage.clickOnAddToWatchlistButton();
portFoliosPage.clickOnWatchlistSideBarButton();
portFoliosPage.clickOnEditWatchlistButton();
portFoliosPage.verifySelectAndUnselectAllStocksInWatchlist();

			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_564_validateSelectAndDeselectStocksHoldingFromAlreadyExistWatchlist",
					"Error on ASW_564_validateSelectAndDeselectStocksHoldingFromAlreadyExistWatchlist: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
