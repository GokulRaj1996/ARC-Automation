package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class 	ASW_2356_AddingStocksToWatchlistEndToEndScenario extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_2356_AddingStocksToWatchlistEndToEndScenario() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_2356_AddingStocksToWatchlistEndToEndScenario";
		try {
			ReportManager.CreateResultFile("ASW_2356_AddingStocksToWatchlistEndToEndScenario",scriptname);

			landingPage.clickStocksTab();
			stocksPage.navigateToWatchlistFromStocksPage();
			sideBarMenuPage.clickWatchListButton();
			portFoliosPage.clickOnEditWatchlistButton();
			portFoliosPage.verifySelectAndUnselectAllStocksInWatchlist();

			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_2356_AddingStocksToWatchlistEndToEndScenario",
					"Error on ASW_2356_AddingStocksToWatchlistEndToEndScenario: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
