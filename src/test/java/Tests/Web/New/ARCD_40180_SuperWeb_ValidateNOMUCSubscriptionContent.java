package Tests.Web.New;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ARCD_40180_SuperWeb_ValidateNOMUCSubscriptionContent extends BaseTestWeb {

	ReportManager ReportManager;



	@Test
	public void ARCD_40180_SuperWeb_ValidateNOMUCSubscriptionContent() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ARCD_40180_SuperWeb_ValidateNOMUCSubscriptionContent", scriptname);

			// Validate Saudi section in Discover page
			landingPage.clickDiscoverTab();
			discoverPage.clickAndValidateNOMUCSubscription();
			discoverPage.ValidateNOMUCSubscriptionContent();

			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ARCD_40180_SuperWeb_ValidateNOMUCSubscriptionContent",
					"ARCD_40180_SuperWeb_ValidateNOMUCSubscriptionContent: /n" + e.getMessage());
			e.printStackTrace();
			Assert.fail("Exception occurred: " + e.getMessage());
		}
	}

}
