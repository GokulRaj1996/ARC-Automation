package Tests.Web;

import Helper.JsonReaderutils;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_481_ForgotUsernameCheckTheValidationForValidNIDAndMobileNumberButNotExistNIN extends BaseTestWeb {


	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_481_ForgotUsernameCheckTheValidationForValidNIDAndMobileNumberButNotExistNIN() {
		ReportManager = new ReportManager(driver);

		String scriptName = "ASW_481_ForgotUsernameCheckTheValidationForValidNIDAndMobileNumberButNotExistNIN";
		try {
			ReportManager.CreateResultFile("ASW_481_ForgotUsernameCheckTheValidationForValidNIDAndMobileNumberButNotExistNIN",scriptName);

			userNameRecoveryPage.clickForgotUserNameLink();

			userNameRecoveryPage.enterNationalID(JsonReaderutils.getValueByKey("Testdata","nonExistsNationalId"));

			userNameRecoveryPage.enterMobileNumber(JsonReaderutils.getValueByKey("Testdata","validMobileNumber"));
			userNameRecoveryPage.validateErrorMassageForNonExistsNINOrMobileNumber("Your National ID does not exist||Kindly ensure to provide valid details");
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_481_ForgotUsernameCheckTheValidationForValidNIDAndMobileNumberButNotExistNIN",
					"Error on ASW_481_ForgotUsernameCheckTheValidationForValidNIDAndMobileNumberButNotExistNIN: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
