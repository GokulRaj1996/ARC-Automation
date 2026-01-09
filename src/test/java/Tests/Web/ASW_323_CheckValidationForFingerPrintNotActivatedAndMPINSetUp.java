package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_323_CheckValidationForFingerPrintNotActivatedAndMPINSetUp extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;


	@Test(priority = 1)
	public void ASW_398_SetUpMPINFromLoginAndSettingCheckValidationForMPIN() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_398_SetUpMPINFromLoginAndSettingCheckValidationForMPIN";
		try {
			ReportManager.CreateResultFile("ASW_398_SetUpMPINFromLoginAndSettingCheckValidationForMPIN",scriptname);
			loginPage.switchToSIT();
			loginPage.enterUsername(JsonReaderutils.getValueByKey("Testdata","validUsername"));
			loginPage.enterPassword(JsonReaderutils.getValueByKey("Testdata","validPassword"));

			loginPage.checkRememberMe();

			loginPage.clickMpin();
			// fivr digits always
			mpinPage.enterMPIN("13579");
			mpinPage.clickOnSetMPIN();
			mpinPage.enterConfirmMPIN("13579");
			mpinPage.clickOnConfirmMPIN();
			driver.getDriver().navigate().refresh();
			//logout
			landingPage.clickUserAvatar();

					landingPage.clickLogout();

			mpinPage.verifyWelcomeUsernameOnMPIN(JsonReaderutils.getValueByKey("Testdata","validUsername"));




			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_398_SetUpMPINFromLoginAndSettingCheckValidationForMPIN",
					"Error on ASW_398_SetUpMPINFromLoginAndSettingCheckValidationForMPIN: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
