package Tests.Web;

import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_748_CheckUserDeleteOneStockAtATime extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_748_CheckUserDeleteOneStockAtATime() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_748_CheckUserDeleteOneStockAtATime";
		try {
			ReportManager.CreateResultFile("ASW_748_CheckUserDeleteOneStockAtATime",scriptname);
//			loginPage.switchToSIT();
//			loginPage.enterUsername(JsonReaderutils.getValueByKey("Testdata","validUsername"));
//			loginPage.enterPassword(JsonReaderutils.getValueByKey("Testdata","validPassword"));
//			loginPage.clickLoginWithoutVerification();
			landingPage.clickStocksTab();
			stocksPage.navigateToWatchlistFromStocksPage();
			sideBarMenuPage.clickWatchListButton();
			portFoliosPage.clickOnEditWatchlistButton();
			portFoliosPage.verifySelectAndUnselectAllStocksInWatchlist();
watchListPage.verifyDeleteOnHoverDeleteButton();

			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_748_CheckUserDeleteOneStockAtATime",
					"Error on ASW_748_CheckUserDeleteOneStockAtATime: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
