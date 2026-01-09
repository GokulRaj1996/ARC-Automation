package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_514_CheckPriceDelayedMessageIfUserNotSubscribed extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_514_CheckPriceDelayedMessageIfUserNotSubscribed() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_514_CheckPriceDelayedMessageIfUserNotSubscribed";
		try {
			ReportManager.CreateResultFile("ASW_514_CheckPriceDelayedMessageIfUserNotSubscribed",scriptname);
			/*loginPage.switchToSIT();
			loginPage.enterUsername(JsonReaderutils.getValueByKey("Testdata","validUsername"));
			loginPage.enterPassword(JsonReaderutils.getValueByKey("Testdata","validPassword"));
			loginPage.clickLoginWithoutVerification();*/
			loginPage.verifySubscribeMessage();
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_514_CheckPriceDelayedMessageIfUserNotSubscribed",
					"Error on ASW_514_CheckPriceDelayedMessageIfUserNotSubscribed: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
