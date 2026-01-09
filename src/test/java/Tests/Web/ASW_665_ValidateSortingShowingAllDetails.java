package Tests.Web;

import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_665_ValidateSortingShowingAllDetails extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_665_ValidateSortingShowingAllDetails() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_665_ValidateSortingShowingAllDetails";
		try {
			ReportManager.CreateResultFile("ASW_665_ValidateSortingShowingAllDetails",scriptname);

watchListPage.clickOnWatchlistSideBarButton();
watchListPage.verifySortingOptions();
watchListPage.verifyCustomOptionForDraggable();
watchListPage.verifyGreenAndRedTexts();



			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_665_ValidateSortingShowingAllDetails",
					"Error on ASW_665_ValidateSortingShowingAllDetails: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
