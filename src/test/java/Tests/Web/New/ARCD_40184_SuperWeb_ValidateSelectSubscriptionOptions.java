package Tests.Web.New;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ARCD_40184_SuperWeb_ValidateSelectSubscriptionOptions extends BaseTestWeb {

	ReportManager ReportManager;



	@Test
	public void ARCD_40184_SuperWeb_ValidateSelectSubscriptionOptions() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ARCD_40184_SuperWeb_ValidateSelectSubscriptionOptions", scriptname);

			// Validate Saudi section in Discover page
			landingPage.clickDiscoverTab();
			discoverPage.clickAndValidateNOMUCSubscription();
			discoverPage.validateSubscriptionOptions();

			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ARCD_40184_SuperWeb_ValidateSelectSubscriptionOptions",
					"ARCD_40184_SuperWeb_ValidateSelectSubscriptionOptions: /n" + e.getMessage());
			e.printStackTrace();
			Assert.fail("Exception occurred: " + e.getMessage());
		}
	}

}
