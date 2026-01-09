package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_610_ToVerifyFunctionalityOfCancelOptionOnDelete extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_610_ToVerifyFunctionalityOfCancelOptionOnDelete() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_610_ToVerifyFunctionalityOfCancelOptionOnDelete";
		try {
			ReportManager.CreateResultFile("ASW_610_ToVerifyFunctionalityOfCancelOptionOnDelete",scriptname);
//			loginPage.switchToSIT();
//			loginPage.enterUsername(JsonReaderutils.getValueByKey("Testdata","validUsername"));
//			loginPage.enterPassword(JsonReaderutils.getValueByKey("Testdata","validPassword"));
//			loginPage.clickLoginWithoutVerification();

watchListPage.clickOnWatchlistSideBarButton();

			watchListPage.verifyCancelOnDeleteWatchlist("test123");

			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_610_ToVerifyFunctionalityOfCancelOptionOnDelete",
					"Error on ASW_610_ToVerifyFunctionalityOfCancelOptionOnDelete: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
