package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_317_503_SuperWeb_priceServiceSubscriptionExpired extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	//@Parameters({"loginusername", "password"})
	@Test(priority = 1)
	public void priceServiceSubscriptionExpired() {
		ReportManager = new ReportManager(driver);
		//System.out.println("VIJAY");
		String scriptname = "ASW_317_SuperWeb_priceServiceSubscriptionExpired";
		try {
			ReportManager.CreateResultFile("ASW_317_503_SuperWeb_priceServiceSubscriptionExpired",scriptname);
			loginPage.switchToSIT();
			loginPage.enterUsername(JsonReaderutils.getValueByKey("Testdata","userLoginNameWithExpiredSubscription"));
			loginPage.enterPassword(JsonReaderutils.getValueByKey("Testdata","userLoginPasswordNameWithExpiredSubscription"));
			loginPage.clickLoginWithoutVerification();
			new LoginPage(driver).enterOTP("0901");
//			loginPage.isMsgVisible("Error!");
			loginPage.isMsgVisible("Your subscription to this service is expired, you");
			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_317_503_SuperWeb_priceServiceSubscriptionExpired",
					"Error on ASW_317_503_SuperWeb_priceServiceSubscriptionExpired: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
