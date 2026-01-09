package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_836_ValidateToCreateWatchlist extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_836_ValidateToCreateWatchlist() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_836_ValidateToCreateWatchlist";
		try {
			ReportManager.CreateResultFile("ASW_836_ValidateToCreateWatchlist",scriptname);
//			loginPage.switchToSIT();
//			loginPage.enterUsername(JsonReaderutils.getValueByKey("Testdata","validUsername"));
//			loginPage.enterPassword(JsonReaderutils.getValueByKey("Testdata","validPassword"));
//			loginPage.clickLoginWithoutVerification();

watchListPage.clickOnWatchlistSideBarButton();
watchListPage.deleteWatchlistIfExists("test123");
watchListPage.deleteWatchlistIfExists("test1");

watchListPage.clickOnCreateWatchlistButton();

			watchListPage.enterWatchlistNameAndClickOnCreateWatchlist("test1");
watchListPage.verifySuccessMessageForCreateWatchlist();

			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_836_ValidateToCreateWatchlist",
					"Error on ASW_836_ValidateToCreateWatchlist: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
