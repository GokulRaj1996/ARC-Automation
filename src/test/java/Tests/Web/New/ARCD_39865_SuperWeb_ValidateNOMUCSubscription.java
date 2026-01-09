package Tests.Web.New;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ARCD_39865_SuperWeb_ValidateNOMUCSubscription extends BaseTestWeb {

	ReportManager ReportManager;



	@Test(description = "ARCD-39865 SuperWeb Validate Saudi in Discover")
	public void ARCD_39865_SuperWeb_ValidateNOMUCSubscription() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ARCD_39865_SuperWeb_ValidateNOMUCSubscription", scriptname);

			// Validate Saudi section in Discover page
			landingPage.clickDiscoverTab();
			discoverPage.clickAndValidateNOMUCSubscription();

			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ARCD_39865_SuperWeb_ValidateNOMUCSubscription",
					"ARCD_39865_SuperWeb_ValidateNOMUCSubscription: /n" + e.getMessage());
			e.printStackTrace();
			Assert.fail("Exception occurred: " + e.getMessage());
		}
	}

}
