package Tests.Web;

import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_662_736_846_ValidateAddStocksAtWatchlistPage extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_662_736_846_ValidateAddStocksAtWatchlistPage() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_662_846_ValidateAddStocksAtWatchlistPage";
		try {
			ReportManager.CreateResultFile("ASW_662_736_846_ValidateAddStocksAtWatchlistPage",scriptname);
//			loginPage.switchToSIT();
//			loginPage.enterUsername(JsonReaderutils.getValueByKey("Testdata","validUsername"));
//			loginPage.enterPassword(JsonReaderutils.getValueByKey("Testdata","validPassword"));
//			loginPage.clickLoginWithoutVerification();

watchListPage.clickOnWatchlistSideBarButton();
watchListPage.verifyErrorMessageToAddMoreThanLimitOfStocks("test123");


			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_662_736_846_ValidateAddStocksAtWatchlistPage",
					"Error on ASW_662_736_846_ValidateAddStocksAtWatchlistPage: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
