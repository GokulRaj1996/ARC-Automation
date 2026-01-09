package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_608_ToVerifySystemBehaviourWhenUserDeleteWatchlist extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_608_ToVerifySystemBehaviourWhenUserDeleteWatchlist() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_608_ToVerifySystemBehaviourWhenUserDeleteWatchlist";
		try {
			ReportManager.CreateResultFile("ASW_608_ToVerifySystemBehaviourWhenUserDeleteWatchlist",scriptname);
//			loginPage.switchToSIT();
//			loginPage.enterUsername(JsonReaderutils.getValueByKey("Testdata","validUsername"));
//			loginPage.enterPassword(JsonReaderutils.getValueByKey("Testdata","validPassword"));
//			loginPage.clickLoginWithoutVerification();

watchListPage.clickOnWatchlistSideBarButton();
watchListPage.verifyDeleteWatchlist("test123");


			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_608_ToVerifySystemBehaviourWhenUserDeleteWatchlist",
					"Error on ASW_608_ToVerifySystemBehaviourWhenUserDeleteWatchlist: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
