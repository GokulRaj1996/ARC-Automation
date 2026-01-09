package Tests.Web.New;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ARCD_39799_SuperWeb_ValidateNoMarketParticipationRequest extends BaseTestWeb {

	ReportManager ReportManager;



	@Test
	public void ARCD_39799_SuperWeb_ValidateNoMarketParticipationRequest() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ARCD_39799_SuperWeb_ValidateNoMarketParticipationRequest", scriptname);

			// Validate Saudi section in Discover page
			landingPage.clickDiscoverTab();
			discoverPage.clickAndValidateNOMarketParticipationRequest();

			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ARCD_39799_SuperWeb_ValidateNoMarketParticipationRequest",
					"ARCD_39799_SuperWeb_ValidateNoMarketParticipationRequest: /n" + e.getMessage());
			e.printStackTrace();
			Assert.fail("Exception occurred: " + e.getMessage());
		}
	}

}
