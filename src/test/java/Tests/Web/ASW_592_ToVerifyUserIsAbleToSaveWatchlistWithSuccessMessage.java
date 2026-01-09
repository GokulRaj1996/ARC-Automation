package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_592_ToVerifyUserIsAbleToSaveWatchlistWithSuccessMessage extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_592_ToVerifyUserIsAbleToSaveWatchlistWithSuccessMessage() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_592_ToVerifyUserIsAbleToSaveWatchlistWithSuccessMessage";
		try {
			ReportManager.CreateResultFile("ASW_592_ToVerifyUserIsAbleToSaveWatchlistWithSuccessMessage",scriptname);
//			loginPage.switchToSIT();
//			loginPage.enterUsername(JsonReaderutils.getValueByKey("Testdata","validUsername"));
//			loginPage.enterPassword(JsonReaderutils.getValueByKey("Testdata","validPassword"));
//			loginPage.clickLoginWithoutVerification();

watchListPage.clickOnWatchlistSideBarButton();


			watchListPage.verifyRenameWatchlist("test1","test123");

			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_592_ToVerifyUserIsAbleToSaveWatchlistWithSuccessMessage",
					"Error on ASW_592_ToVerifyUserIsAbleToSaveWatchlistWithSuccessMessage: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
