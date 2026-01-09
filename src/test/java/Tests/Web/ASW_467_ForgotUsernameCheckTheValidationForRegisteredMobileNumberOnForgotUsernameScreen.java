package Tests.Web;

import Helper.JsonReaderutils;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_467_ForgotUsernameCheckTheValidationForRegisteredMobileNumberOnForgotUsernameScreen extends BaseTestWeb {


	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_467_ForgotUsernameCheckTheValidationForRegisteredMobileNumberOnForgotUsernameScreen() {
		ReportManager = new ReportManager(driver);

		String scriptName = "ASW_467_ForgotUsernameCheckTheValidationForRegisteredMobileNumberOnForgotUsernameScreen";
		try {
			ReportManager.CreateResultFile("ASW_467_ForgotUsernameCheckTheValidationForRegisteredMobileNumberOnForgotUsernameScreen",scriptName);

			userNameRecoveryPage.clickForgotUserNameLink();

// Validate prefix
			userNameRecoveryPage.validateMobileNumberPrefix(JsonReaderutils.getValueByKey("Testdata","mobileNumberPrefix"));

			// Validate Error message for invalid mobile number
			userNameRecoveryPage.enterMobileNumber(JsonReaderutils.getValueByKey("Testdata","invalidMobileNumber"));
			userNameRecoveryPage.validateMobileNumberErrorMessage("Please enter a valid mobile number");

			// Validate error message for non numeric mobile number
			userNameRecoveryPage.enterMobileNumber(JsonReaderutils.getValueByKey("Testdata","alphaNumericMobileNumber"));
			userNameRecoveryPage.validateMobileNumberErrorMessage("Please enter a valid mobile number");

			// Validate no error for valid mobile number
			userNameRecoveryPage.enterMobileNumber(JsonReaderutils.getValueByKey("Testdata","validMobileNumber"));
			userNameRecoveryPage.validateNoErrorMassageForMobileNumber();
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_467_ForgotUsernameCheckTheValidationForRegisteredMobileNumberOnForgotUsernameScreen",
					"Error on ASW_467_ForgotUsernameCheckTheValidationForRegisteredMobileNumberOnForgotUsernameScreen: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
