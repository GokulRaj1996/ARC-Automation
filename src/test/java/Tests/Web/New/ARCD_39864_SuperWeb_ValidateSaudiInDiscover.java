package Tests.Web.New;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ARCD_39864_SuperWeb_ValidateSaudiInDiscover extends BaseTestWeb {

	ReportManager ReportManager;



	@Test(description = "ARCD-39865 SuperWeb Validate Saudi in Discover")
	public void ARCD_39864_SuperWeb_ValidateSaudiInDiscover() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ARCD_39864_SuperWeb_ValidateSaudiInDiscover", scriptname);

			// Validate Saudi section in Discover page
			landingPage.clickDiscoverTab();
			discoverPage.validateMarketRequestsUnderDiscoverPage();

			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ARCD_39864_SuperWeb_ValidateSaudiInDiscover",
					"Error on ARCD_39864_SuperWeb_ValidateSaudiInDiscover: /n" + e.getMessage());
			e.printStackTrace();
			Assert.fail("Exception occurred: " + e.getMessage());
		}
	}

}
