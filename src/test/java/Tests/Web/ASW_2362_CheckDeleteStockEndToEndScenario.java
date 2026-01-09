package Tests.Web;

import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_2362_CheckDeleteStockEndToEndScenario extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_2362_CheckDeleteStockEndToEndScenario() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_2362_CheckDeleteStockEndToEndScenario";
		try {
			ReportManager.CreateResultFile("ASW_2362_CheckDeleteStockEndToEndScenario",scriptname);
//			loginPage.switchToSIT();
//			loginPage.enterUsername(JsonReaderutils.getValueByKey("Testdata","validUsername"));
//			loginPage.enterPassword(JsonReaderutils.getValueByKey("Testdata","validPassword"));
//			loginPage.clickLoginWithoutVerification();
			landingPage.clickStocksTab();
			stocksPage.navigateToWatchlistFromStocksPage();
			sideBarMenuPage.clickWatchListButton();
			portFoliosPage.clickOnEditWatchlistButton();
			portFoliosPage.verifySelectAndUnselectAllStocksInWatchlist();
//			watchListPage.verifyDeleteOnHoverDeleteButton();
			portFoliosPage.clickOnEditWatchlistButton();
            watchListPage.verifyDeleteOnCheckBoxes("Riyad Bank");
			watchListPage.verifyDeleteOnHoverDeleteButton();
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_2362_CheckDeleteStockEndToEndScenario",
					"Error on ASW_2362_CheckDeleteStockEndToEndScenario: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
