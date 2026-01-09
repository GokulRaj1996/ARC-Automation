package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_850_ValidateTheNamingConventionOfWatchlist extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_850_ValidateTheNamingConventionOfWatchlist() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_850_ValidateTheNamingConventionOfWatchlist";
		try {
			ReportManager.CreateResultFile("ASW_850_ValidateTheNamingConventionOfWatchlist",scriptname);
//			loginPage.switchToSIT();
//			loginPage.enterUsername(JsonReaderutils.getValueByKey("Testdata","validUsername"));
//			loginPage.enterPassword(JsonReaderutils.getValueByKey("Testdata","validPassword"));
//			loginPage.clickLoginWithoutVerification();

watchListPage.clickOnWatchlistSideBarButton();

watchListPage.enterWatchlistNameAndClickOnCreateWatchlist("test_");

			watchListPage.verifyErrorMessageForInvalidWatchlist();


			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_850_ValidateTheNamingConventionOfWatchlist",
					"Error on ASW_850_ValidateTheNamingConventionOfWatchlist: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
