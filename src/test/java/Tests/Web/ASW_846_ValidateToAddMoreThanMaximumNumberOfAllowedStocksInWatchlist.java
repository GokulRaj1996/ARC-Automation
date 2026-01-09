package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_846_ValidateToAddMoreThanMaximumNumberOfAllowedStocksInWatchlist extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_846_ValidateToAddMoreThanMaximumNumberOfAllowedStocksInWatchlist() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_846_ValidateToAddMoreThanMaximumNumberOfAllowedStocksInWatchlist";
		try {
			ReportManager.CreateResultFile("ASW_846_ValidateToAddMoreThanMaximumNumberOfAllowedStocksInWatchlist",scriptname);
//			loginPage.switchToSIT();
//			loginPage.enterUsername(JsonReaderutils.getValueByKey("Testdata","validUsername"));
//			loginPage.enterPassword(JsonReaderutils.getValueByKey("Testdata","validPassword"));
//			loginPage.clickLoginWithoutVerification();

watchListPage.clickOnWatchlistSideBarButton();
watchListPage.verifyErrorMessageToAddMoreThanLimitOfStocks("test123");


			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_846_ValidateToAddMoreThanMaximumNumberOfAllowedStocksInWatchlist",
					"Error on ASW_846_ValidateToAddMoreThanMaximumNumberOfAllowedStocksInWatchlist: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
