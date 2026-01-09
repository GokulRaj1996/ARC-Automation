package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_398_SetUpMPINFromLoginAndSettingCheckValidationForMPIN extends BaseTestWeb {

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
			loginPage.clickMpin();
			// fivr digits always
			mpinPage.enterMPIN("159");
			mpinPage.verifyMPINErrorMessage("Five digits always and numeric only 0-9 ( spaces or any special characters not allowed)");

			// Consecutive numbers
			mpinPage.enterMPIN("11156");
			mpinPage.verifyMPINErrorMessage("Consecutive numbers (example: invalid - 12345 or 54321) or repeated by more than two numbers (example: invalid - 11156 or 11544, valid - 11248)");

			// valid MPIN
			/*mpinPage.enterMPIN("15968");
			mpinPage.clickOnSetMPIN();
			mpinPage.enterConfirmMPIN("15968");
			mpinPage.clickOnConfirmMPIN();
			mpinPage.verifyDashboardPage();


			mpinPage.enterMPIN("02481");
			mpinPage.clickOnSetMPIN();
			mpinPage.enterConfirmMPIN("02481");
			mpinPage.clickOnConfirmMPIN();
			mpinPage.verifyDashboardPage();

			mpinPage.enterMPIN("13579");
			mpinPage.clickOnSetMPIN();
			mpinPage.enterConfirmMPIN("13579");
			mpinPage.clickOnConfirmMPIN();
			mpinPage.verifyDashboardPage();

			mpinPage.enterMPIN("02468");
			mpinPage.clickOnSetMPIN();
			mpinPage.enterConfirmMPIN("02468");
			mpinPage.clickOnConfirmMPIN();
			mpinPage.verifyDashboardPage();

			mpinPage.enterMPIN("51627");
			mpinPage.clickOnSetMPIN();
			mpinPage.enterConfirmMPIN("51627");
			mpinPage.clickOnConfirmMPIN();
			mpinPage.verifyDashboardPage();

			mpinPage.enterMPIN("51627");
			mpinPage.clickOnSetMPIN();
			mpinPage.enterConfirmMPIN("51627");
			mpinPage.clickOnConfirmMPIN();
			mpinPage.verifyDashboardPage();*/

			//verification failed of existing MOIN






			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_398_SetUpMPINFromLoginAndSettingCheckValidationForMPIN",
					"Error on ASW_398_SetUpMPINFromLoginAndSettingCheckValidationForMPIN: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
