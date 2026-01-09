package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LandingPage;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import Pages.Web.LoginPage;
import Report.ReportManager;

public class ASW_314_loginWithInValidUserName extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	//@Parameters({"loginusername", "password"})
	@Test(priority = 1)
	public void asw314loginWithInValidUserName() {
		ReportManager = new ReportManager(driver);
		//System.out.println("VIJAY");
		String scriptname = "ASW_314_loginWithInValidUserName";
		try {
			ReportManager.CreateResultFile("ASW_314_loginWithInValidUserName",scriptname);
			loginPage.switchToSIT();
			loginPage.enterUsername(JsonReaderutils.getValueByKey("Testdata","invalidUserLoginName"));
			loginPage.enterPassword(JsonReaderutils.getValueByKey("Testdata","invalidOPassword"));
			loginPage.clickLoginWithoutVerification();
			loginPage.isMsgVisible("Error!");
			loginPage.isMsgVisible("Username/NIN or Password is incorrect. Please try again");
			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_314_LoginWithInValidUserName",
					"Error on ASW_314_LoginWithInValidUserName: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
