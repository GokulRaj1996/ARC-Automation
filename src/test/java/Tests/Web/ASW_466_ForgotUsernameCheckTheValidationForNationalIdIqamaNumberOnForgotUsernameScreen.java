package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.UserNameRecoveryPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_466_ForgotUsernameCheckTheValidationForNationalIdIqamaNumberOnForgotUsernameScreen extends BaseTestWeb {


	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_466_ForgotUsernameCheckTheValidationForNationalIdIqamaNumberOnForgotUsernameScreen() {
		ReportManager = new ReportManager(driver);

		String scriptName = "ASW_466_ForgotUsernameCheckTheValidationForNationalIdIqamaNumberOnForgotUsernameScreen";
		try {
			ReportManager.CreateResultFile("ASW_466_ForgotUsernameCheckTheValidationForNationalIdIqamaNumberOnForgotUsernameScreen",scriptName);

			userNameRecoveryPage.clickForgotUserNameLink();

//valid national ID for no error message
			userNameRecoveryPage.enterNationalID(JsonReaderutils.getValueByKey("Testdata","validNationalId"));
			userNameRecoveryPage.validateNoErrorMassageForNationalId();

//enter blank national id to verify error message
			userNameRecoveryPage.enterNationalID("");
			userNameRecoveryPage.validateErrorMassage("National id or Iqama id is required");

//enter less than 10 digit national id to verify error message
			userNameRecoveryPage.enterNationalID(JsonReaderutils.getValueByKey("Testdata","lessThankTenDigitNationalId"));
			userNameRecoveryPage.validateErrorMassage("Please enter a valid National ID/ Iqama number");

//enter less than 10 digit and non number national id to verify error message
			userNameRecoveryPage.enterNationalID(JsonReaderutils.getValueByKey("Testdata","alphaNumericNationalId"));
			userNameRecoveryPage.validateErrorMassage("Please enter a valid National ID/ Iqama number");

			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_466_ForgotUsernameCheckTheValidationForNationalIdIqamaNumberOnForgotUsernameScreen",
					"Error on ASW_466_ForgotUsernameCheckTheValidationForNationalIdIqamaNumberOnForgotUsernameScreen: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
