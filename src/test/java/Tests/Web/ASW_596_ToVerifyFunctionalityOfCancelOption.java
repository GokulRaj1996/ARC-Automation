package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_596_ToVerifyFunctionalityOfCancelOption extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_596_ToVerifyFunctionalityOfCancelOption() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_596_ToVerifyFunctionalityOfCancelOption";
		try {
			ReportManager.CreateResultFile("ASW_596_ToVerifyFunctionalityOfCancelOption",scriptname);
//			loginPage.switchToSIT();
//			loginPage.enterUsername(JsonReaderutils.getValueByKey("Testdata","validUsername"));
//			loginPage.enterPassword(JsonReaderutils.getValueByKey("Testdata","validPassword"));
//			loginPage.clickLoginWithoutVerification();

watchListPage.clickOnWatchlistSideBarButton();

			watchListPage.verifyCancelOptionInWatchlist("test123","test1234");

			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_596_ToVerifyFunctionalityOfCancelOption",
					"Error on ASW_596_ToVerifyFunctionalityOfCancelOption: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
